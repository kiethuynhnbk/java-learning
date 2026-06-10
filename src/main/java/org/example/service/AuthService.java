package org.example.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Optional;

@Service
public class AuthService {

    // Hardcoded credentials for learning purposes — replace with DB in production
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "secret";

    // Must be >= 32 bytes for HMAC-SHA256
    private static final String JWT_SECRET = "java-learning-secret-key-minimum-32bytes!";
    private static final long TOKEN_EXPIRY_MS = 3_600_000; // 1 hour

    public Optional<String> login(String username, String password) {
        if (!VALID_USERNAME.equals(username) || !VALID_PASSWORD.equals(password)) {
            return Optional.empty();
        }
        return Optional.of(generateToken(username));
    }

    private String generateToken(String username) {
        SecretKey key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes(StandardCharsets.UTF_8));
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + TOKEN_EXPIRY_MS))
                .signWith(key)
                .compact();
    }
}
