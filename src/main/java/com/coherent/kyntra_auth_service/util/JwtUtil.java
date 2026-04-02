package com.coherent.kyntra_auth_service.util;


import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.exception.CustomException;
import com.coherent.kyntra_auth_service.exception.RefreshTokenExpiredException;
import com.coherent.kyntra_auth_service.model.UserRole;
import com.coherent.kyntra_auth_service.model.Users;
import com.coherent.kyntra_auth_service.repository.UserRoleRepository;
import com.coherent.kyntra_auth_service.response.TokenResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class JwtUtil {

    private final UserRoleRepository userRoleRepository;

    @Value("${spring.jwt.password}")
    private String secret;

    @Value("${jwt.token-validity}")
    private Long accessValidity;

    @Value("${jwt.refresh-token-validity}")
    private Long refreshValidity;


    private final Logger log = LoggerFactory.getLogger(JwtUtil.class);

    public JwtUtil(UserRoleRepository userRoleRepository) {
        this.userRoleRepository = userRoleRepository;
    }

    public TokenResponse generateToken(Users users) {


        log.info("Generating tokens for userId={} email={}", users.getId(), users.getEmail());
        TokenResponse tokenResponse = new TokenResponse();

        String accessToken = generateAuthToken(users, "AccessToken");
        String refreshToken = generateAuthToken(users, "RefreshToken");

        tokenResponse.setAccessToken(accessToken);
        tokenResponse.setRefreshToken(refreshToken);
        tokenResponse.setExpiresIn(CommonConstants.EXPIRY_TIME);

        log.info("Generated AccessToken & RefreshToken for userId={}", users.getId());
        return tokenResponse;
    }

    private String generateAuthToken(Users users, String tokenType) {

        Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        log.debug("Generating {} for userId={}", tokenType, users.getId());

        Map<String, Object> claims;
        Date expiry = new Date();

        if (tokenType.equals("AccessToken")) {
            expiry = new Date(System.currentTimeMillis() + accessValidity);
        } else if (tokenType.equals("RefreshToken")) {
            expiry = new Date(System.currentTimeMillis() + refreshValidity);
        }

        claims = getClaims(users);

        log.debug("{} generated successfully for userId={}", tokenType, users.getId());
        return Jwts.builder()
                .addClaims(claims)
                .setSubject(users.getEmail())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

    }

    private Map<String, Object> getClaims(Users users) {

        log.debug("Building JWT claims for userId={}", users.getId());
        Map<String, Object> claims = new HashMap<>();

        claims.put("id", users.getId());
        claims.put("email", users.getEmail());

        List<UserRole> roles = userRoleRepository.findByUserId(users.getId());

        if (roles.isEmpty()) {

            log.error("No roles found for userId={}", users.getId());
            throw new CustomException(("No roles found for userId"));
        }

        List<String> roleNames = new ArrayList<>();
        for (UserRole role : roles) {
            roleNames.add(role.getRole().getRoleName());
        }

        claims.put("roles", roleNames);

        log.debug("Claims created for userId={} roles={}", users.getId(), roleNames);
        return claims;
    }

    public Claims parseToken(String jwtToken) {

        log.debug("Parsing JWT token...");

        try {
            Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(jwtToken)
                    .getBody();

            log.debug("JWT parsed successfully for subject={}", claims.getSubject());

            return claims;
        } catch (Exception ex) {
            throw new RefreshTokenExpiredException(ex.getMessage());
        }
    }


    public Boolean isTokenExpired(Claims claims) {

        try {
            Date exp = claims.getExpiration();
            boolean expired = (exp == null) || exp.before(new Date(System.currentTimeMillis()));

            log.debug("Token expiry check -> expired={}", expired);

            return expired;
        } catch (Exception e) {
            throw new RefreshTokenExpiredException("refresh token expired" + e.getMessage());
        }
    }

    @Bean
    public PasswordEncoder getPasswordCode() {
        return new BCryptPasswordEncoder();
    }
}
