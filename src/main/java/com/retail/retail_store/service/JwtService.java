package com.retail.retail_store.service;

import com.retail.retail_store.model.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.retail.retail_store.repository.UserRepository;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {

    private static final String JWT_SECRET = "supersecretkeysupersecretkeysupersecretkey";

    private final Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes());
    @Autowired
    private UserRepository userRepository;
    public String generateToken(String username) {
        User user = userRepository.findByUsername(username).orElseThrow();
        return Jwts.builder()
                .setSubject(username)
                .claim("role", user.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1 hour
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody().getSubject();
    }

    public boolean validateToken(String token, String username) {
        return extractUsername(token).equals(username) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token) {
        Date expiration = Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody().getExpiration();
        return expiration.before(new Date());
    }
}
