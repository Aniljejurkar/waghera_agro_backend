package Nimbja.Security.Solutions.WagheraAgro.util;

import Nimbja.Security.Solutions.WagheraAgro.modal.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.*;

@Component
public class JwtUtil {

    @Value("${security.jwt.expiration-time}")
    private long EXPIRATION_TIME; // 1 hours

    private final Key key;

    public JwtUtil(@Value("${security.jwt.secret-key}") String secretKey,
                   @Value("${security.jwt.expiration-time}") long expirationTime) {
        this.key = Keys.hmacShaKeyFor(secretKey.getBytes());
        this.EXPIRATION_TIME = expirationTime;
    }

    // 🔧 Updated: Takes User object to include role in claims
    public String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("role", user.getRole().name()) // for frontend, if needed
                .claim("authorities", "ROLE_" + user.getRole().name()) // important for Spring
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)   // only works for SecretKey type keys
                .compact();
    }

    // ✅ Extract username/email from token
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // 🧪 Validate token
    public boolean validateToken(String token, String userEmail) {
        final String extractedEmail = extractUsername(token);
        return (userEmail.equals(extractedEmail)) && !isTokenExpired(token);
    }

    // ❌ Check if token is expired
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    // 🧬 Parse claims
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Extract authorities as a list of strings
    public List<String> extractAuthorities(String token) {
        String authorities = getClaims(token).get("authorities", String.class);
        if (authorities == null || authorities.isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.asList(authorities.split(","));
    }
}
