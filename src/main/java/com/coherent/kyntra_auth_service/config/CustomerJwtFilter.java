package com.coherent.kyntra_auth_service.config;

import com.coherent.kyntra_auth_service.util.CustomerJwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

public class CustomerJwtFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(CustomerJwtFilter.class);

    private final CustomerJwtUtil customerJwtUtil;

    public CustomerJwtFilter(CustomerJwtUtil customerJwtUtil) {
        this.customerJwtUtil = customerJwtUtil;
    }
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return !request.getRequestURI().startsWith("/customer/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        String jwtToken = null;

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwtToken = authHeader.substring(7);
        }

        if (jwtToken != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {

                Claims claims = customerJwtUtil.parseToken(jwtToken);

                if (Boolean.FALSE==customerJwtUtil.isTokenExpired(claims)) {

                    Long customerId = claims.get("customerId", Long.class);
                    String phone = claims.get("phone", String.class);
                    String email = claims.get("email", String.class);


                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    phone,
                                    null,
                                    Collections.emptyList()
                            );

                    authentication.setDetails(
                            new WebAuthenticationDetailsSource().buildDetails(request)
                    );

                    SecurityContextHolder.getContext().setAuthentication(authentication);


                    log.debug("Customer authenticated: id={} phone={} email={}",
                            customerId, phone, email);
                }

            } catch (Exception ex) {
                log.error("JWT authentication failed: {}", ex.getMessage());
            }
        }

        filterChain.doFilter(request, response);

    }
}
