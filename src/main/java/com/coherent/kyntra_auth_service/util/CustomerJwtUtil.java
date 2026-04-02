package com.coherent.kyntra_auth_service.util;

import com.coherent.kyntra_auth_service.constants.CommonConstants;
import com.coherent.kyntra_auth_service.exception.RefreshTokenExpiredException;
import com.coherent.kyntra_auth_service.model.Customer;
import com.coherent.kyntra_auth_service.response.TokenResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.sql.Date;
import java.util.HashMap;
import java.util.Map;
@Component
public class CustomerJwtUtil {

    @Value("${spring.jwt.password}")
    private String secret;

    @Value("${jwt.token-validity}")
    private Long accessValidity;

    @Value("${jwt.refresh-token-validity}")
    private Long refreshValidity;

    private final Logger log = LoggerFactory.getLogger(CustomerJwtUtil.class);



    public TokenResponse generateToken(Customer customer) {

        log.info("Generating tokens for customerId={} phone={}",
                customer.getId(), customer.getPhoneNumber());

        TokenResponse response = new TokenResponse();

        response.setAccessToken(generateAuthToken(customer, "AccessToken"));
        response.setRefreshToken(generateAuthToken(customer, "RefreshToken"));
        response.setExpiresIn(CommonConstants.EXPIRY_TIME);

        return response;
    }

    private String generateAuthToken(Customer customer, String tokenType) {

        Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        Date expiry;
        if ("AccessToken".equals(tokenType)) {
            expiry = new Date(System.currentTimeMillis() + accessValidity);
        } else {
            expiry = new Date(System.currentTimeMillis() + refreshValidity);
        }

        Map<String, Object> claims = getClaims(customer);

        return Jwts.builder()
                .addClaims(claims)
                .setSubject(customer.getPhoneNumber())
                .setIssuedAt(new java.util.Date(System.currentTimeMillis()))
                .setExpiration(expiry)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }


    private Map<String, Object> getClaims(Customer customer) {

        Map<String, Object> claims = new HashMap<>();

        claims.put("customerId", customer.getId());
        claims.put("phone", customer.getPhoneNumber());
        claims.put("email", customer.getEmail());

        return claims;
    }



    public Claims parseToken(String jwtToken) {

        try {
            Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

            return Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(jwtToken)
                    .getBody();

        } catch (Exception ex) {
            throw new RefreshTokenExpiredException(ex.getMessage());
        }
    }

    public Boolean isTokenExpired(Claims claims) {

        try {
            return claims.getExpiration().before(new java.util.Date(System.currentTimeMillis()));
        } catch (Exception e) {
            throw new RefreshTokenExpiredException("Token expired");
        }
    }
}
