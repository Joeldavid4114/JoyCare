package com.modus.JoyCare.Jwt;

import com.modus.JoyCare.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private static final String SECRET = "THIS_IS_A_256_BIT_SECRET_KEY_CHANGE_IT_1234567890ABCDE";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 5; // 5 hours

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    // ---------------------------------------------------
    // Generate JWT with id + email + role
    // ---------------------------------------------------
    public String generateToken(User user) {

        Map<String, Object> claims = new HashMap<>();
        claims.put("id", user.getId());
        claims.put("email", user.getEmail());
        claims.put("role", user.getRole());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // Extract email from token
    public String extractEmail(String token) {
        return extractClaims(token).getSubject();
    }

    // Extract role
    public String extractRole(String token) {
        return extractClaims(token).get("role", String.class);
    }

    // Extract user id
    public Long extractUserId(String token) {
        Integer id = extractClaims(token).get("id", Integer.class);
        return id != null ? id.longValue() : null;
    }

    // Extract all claims
    private Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Validate token (email matches + not expired)
    public boolean isTokenValid(String token, String emailFromDb) {
        String emailFromToken = extractEmail(token);
        return emailFromDb.equals(emailFromToken) && !isTokenExpired(token);
    }

    // Token expired?
    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }
}
