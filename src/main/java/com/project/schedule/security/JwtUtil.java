package com.project.schedule.security;

import com.project.schedule.entity.Role;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    private static final String SECRET =
            "very-very-very-very-secret-key-1234567890";


    public static String generateToken(Long userId, Role role) {
        return Jwts.builder()
                .subject(userId.toString())
                .claim("role", role == null ? Role.USER.name() : role.name())
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)
                )
                .signWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
                .compact();
    }

    public static Long parseToken(String token) {
        return Long.valueOf(parseClaims(token).getSubject());
    }

    public static Claims parseClaims(String token) {
        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
