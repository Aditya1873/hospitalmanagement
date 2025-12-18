package com.hms.hms_backend.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtTokenProvider {

    private final Key SECRET_KEY;
    private final long EXPIRATION_TIME = 86400000; // 24 hours

    public JwtTokenProvider() {
        // Secure 512-bit HS512 Base64 key
        String base64Key = "wpJpNjm6RZlC1kYxYTCNfuFJ/1iG7j4NLLg0WJVqHRzcwGmC68SC8xofOeF9I3ot8kfbXUTWvkbyvxM1zfo9rQ==";

        byte[] decodedKey = Base64.getDecoder().decode(base64Key);
        this.SECRET_KEY = Keys.hmacShaKeyFor(decodedKey);
    }

    // Generate token from user email + role
    public String generateTokenFromUser(com.hms.hms_backend.model.User user) {
        return generateToken(user.getEmail(), user.getRole().name());
    }

    // Generate the JWT
    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY, SignatureAlgorithm.HS512)
                .compact();
    }

    // Extract email from token
    public String getEmailFromToken(String token) {
        return getClaims(token).getSubject();
    }

    // Extract role from token
    public String getRoleFromToken(String token) {
        return (String) getClaims(token).get("role");
    }

    // Validate JWT
    public boolean validateToken(String token) {
        try {
            getClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Get all claims
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
