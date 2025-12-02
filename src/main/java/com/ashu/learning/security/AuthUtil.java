package com.ashu.learning.security;

import com.ashu.learning.models.User;
import com.ashu.learning.services.RefreshTokenService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthUtil {

    private final RefreshTokenService refreshTokenService;

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(
            jwtSecretKey.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateAccessToken(User user) {
        return Jwts.builder()
            .subject(user.getUsername())
            .claim("userId", user.getId().toString()) // what is this for. what is the difference between the claims and claim
            .claim("role", user.getRole().name())
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + 10 * 60 * 1000))
            .signWith(getSecretKey())
            .compact(); // what this means?
    }

    public String generateRefreshToken(User user) {
        String refreshToken = Jwts.builder()
            .subject(user.getUsername())
            .claim("userId", user.getId().toString())
            .claim("role", user.getRole().name())
            .issuedAt(new Date())
            .expiration(
                new Date(System.currentTimeMillis() + 30 * 60 * 60 * 1000)
            )
            .signWith(getSecretKey())
            .compact();
        refreshTokenService.saveRefreshToken(user, refreshToken);
        return refreshToken;
    }

    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parser()
            .verifyWith(getSecretKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
        return claims.getSubject();
    }
}
