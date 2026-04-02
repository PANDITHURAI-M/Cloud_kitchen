package com.coherent.kyntra_auth_service.config;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.constants.ErrorConstant;
import com.coherent.kyntra_auth_service.dto.UserDto;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.model.UserRole;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.UserRoleRepository;
import com.coherent.kyntra_auth_service.repository.UsersRepository;
import com.coherent.kyntra_auth_service.util.JwtUtil;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UsersRepository usersRepository;
    private final UserRoleRepository userRoleRepository;


    private final Logger log = LoggerFactory.getLogger(JwtFilter.class);

    private final Map<String, Bucket> cache = new ConcurrentHashMap<>();



    private final ObjectMapper objectMapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public JwtFilter(JwtUtil jwtUtil, UsersRepository usersRepository, UserRoleRepository userRoleRepository) {
        this.jwtUtil = jwtUtil;
        this.usersRepository = usersRepository;
        this.userRoleRepository = userRoleRepository;
    }



    private Bucket createNewBucket() {

        log.info("Creating a new rate-limit bucket");

        Bandwidth limit = Bandwidth.builder()
                .capacity(CommonConstants.FOUR)
                .refillIntervally(CommonConstants.FOUR, Duration.ofMinutes(CommonConstants.MIN))
                .build();

        return Bucket.builder()
                .addLimit(limit)
                .build();
    }


    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain) throws IOException,ServletException {

        log.info("Incoming request: {} {}", request.getMethod(), request.getRequestURI());
        try {

            String uri = request.getRequestURI();

              if(uri.contains("/auth/login") && "POST".equalsIgnoreCase(request.getMethod())){

                  log.debug("Processing login rate-limit check");
                  String loginEmail = request.getHeader("X-Login-Email");


                  if(loginEmail == null || loginEmail.isBlank()){
                      log.warn("Missing login identifier header");
                      response.sendError(HttpServletResponse.SC_CONFLICT,"Missing login identifier");
                      return;
                  }

                  String email = loginEmail.toLowerCase();

                  Bucket bucket = cache.computeIfAbsent(email, c -> createNewBucket());

                  if (!bucket.tryConsume(CommonConstants.ONE)) {

                      log.warn("Rate-limit exceeded for login email: {}", email);
                      response.setStatus(ErrorConstant.SC_TOO_MANY_REQUEST);
                      response.getWriter().write("Too many login attempts. Try again later.");
                      return;
                  }
              }

            if (skipFilter(request)) {

                log.info("Skipping filter for URI {}", uri);
                filterChain.doFilter(request, response);
                return;
            }
            String jwtToken = extractJwtToken(request.getHeader("Authorization"));
            if (jwtToken==null){
                log.info("JWT token missing");
                throw new ServletException("JWT token is null ");
            }

            log.info("JWT token extracted successfully. Processing…");
            processJwtToken(jwtToken, request);
            log.info("UserContext after JWT: {}", UserContextHolder.getUserDto());
            filterChain.doFilter(request,response);

        } catch (ExpiredJwtException ex) {

            log.warn("JWT expired: {}", ex.getMessage());
            handleException(response,HttpServletResponse.SC_UNAUTHORIZED,ex.getMessage());
        }catch (ServletException ex){

            log.warn("Servlet exception: {}", ex.getMessage());
            handleException(response,HttpServletResponse.SC_FORBIDDEN,ex.getMessage());
        }catch (Exception ex){

            log.error("Unexpected error: {}", ex.getMessage(), ex);
            handleException(response,HttpServletResponse.SC_INTERNAL_SERVER_ERROR,ex.getMessage());
        }

    }

    private void handleException(@NonNull HttpServletResponse response, int status, String message) throws IOException {

        log.error("Sending error response: {} - {}", status, message);
        response.setStatus(status);
        response.setContentType("application/json");
        response.setHeader("Access-Control-Allow-Origin","*");

        Map<String,Object> errorResponse=new HashMap<>();
        errorResponse.put("statusCode", status);
        errorResponse.put("message", message);
        response.getWriter().write(objectMapper.writeValueAsString(errorResponse));

    }


    public  void processJwtToken(String jwtToken, @NonNull HttpServletRequest request) {

        Claims claims = jwtUtil.parseToken(jwtToken);
        Date expiry = claims.getExpiration();

        log.info("Access token is expired");
        if (expiry.before(new Date())) {
            log.info("Access token is expired");
            throw new CustomException("Access token is expired");
        }

        if (SecurityContextHolder.getContext().getAuthentication() == null) {

            Long userId = claims.get("id", Long.class);
            log.info("Extracted userId={} from claims", userId);

            Users user = usersRepository.findByIdAndIsActiveTrue(userId)
                    .orElseThrow(() -> {
                        log.error("User not found for userId={}", userId);
                        return new CustomException("user not found");
                    });

            UserDetails userDetails = createUserDetails(user);
            authenticationWithJwtToken(userDetails,request);
            UserDto userDto = setUserDtoDetails(claims);
            UserContextHolder.setUserDto(userDto);

            log.info("User authenticated: email={}", user.getEmail());
        }

    }

    public void authenticationWithJwtToken(UserDetails userDetails, @NonNull HttpServletRequest request) {


            log.info("Setting authentication in SecurityContext for user={}", userDetails.getUsername());
            UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(
                    userDetails,null,userDetails.getAuthorities()
            );
            authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);


    }

    public UserDto setUserDtoDetails(Claims claims) {

        log.info("Converting JWT claims into UserDto");
        UserDto userDto = new UserDto();
        userDto.setEmail(claims.get("email", String.class));
        userDto.setId(claims.get("id", Long.class));
        userDto.setRole(claims.get("role", String.class));
        return userDto;
    }

    public UserDetails createUserDetails(Users user) {

        List<UserRole> roles = userRoleRepository.findByUserId(user.getId());

        if (roles == null || roles.isEmpty()) {

            log.error("No roles found for userId {}", user.getId());
            throw new CustomException("No roles found for userId " + user.getId());
        }

        List<GrantedAuthority> authorities = new ArrayList<>();
        for (UserRole userRole : roles) {
            String roleName = userRole.getRole() != null ? userRole.getRole().getRoleName() : null;
            if (roleName != null && !roleName.isBlank()) {
                authorities.add(new SimpleGrantedAuthority("ROLE_" + roleName));
            }
        }

        if (authorities.isEmpty()) {
            throw new CustomException("User has no valid roles for userId " + user.getId());
        }

        log.debug("Authorities for userId={} -> {}", user.getId(), authorities);
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPasswordHash(),
                authorities
        );
    }


    public String extractJwtToken(String authorization) {

        log.info("Extracting JWT from Authorization header");
        return (authorization != null && authorization.startsWith("Bearer ")) ?
                authorization.substring(7) : null;
    }


    private boolean skipFilter(@NonNull HttpServletRequest request) {
        String uri = request.getRequestURI();
        List<String> skipList = List.of(
                "/v1/auth",
                "/actuator/health",
                "/favicon.ico"
        );

        return skipList.stream().anyMatch(uri::startsWith)
                || StringUtils.isBlank(request.getHeader("Authorization"));
    }
}
