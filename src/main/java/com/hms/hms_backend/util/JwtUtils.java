package com.hms.hms_backend.util;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class JwtUtils {

    /**
     * Extract JWT token from Authorization header
     */
    public String getJwtFromHeader(HttpServletRequest request) {

        String bearerToken = request.getHeader("Authorization");

        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // remove "Bearer "
        }

        return null;
    }

    /**
     * Extract userId from JWT if you store "userId" claim in token
     * (Optional based on your implementation)
     */
    public Long extractUserIdFromToken(String token, String claimKey) {
        try {
            return Long.parseLong(claimKey);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Check if Authorization header exists
     */
    public boolean hasAuthorizationHeader(HttpServletRequest request) {

        String header = request.getHeader("Authorization");
        return (header != null && header.startsWith("Bearer "));
    }
}
