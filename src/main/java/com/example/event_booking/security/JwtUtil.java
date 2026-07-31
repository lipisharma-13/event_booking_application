package com.example.event_booking.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	 private static final String SECRET = "your_very_secret_key_that_is_long_enough_for_sha256";
	    private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
	    private final long EXPIRATION_TIME = 86400000; // 24 hours

	    public String generateToken(int userId, String email) {
	        Map<String, Object> claims = new HashMap<>();
	        claims.put("userId", userId);
	        
	        return Jwts.builder()
	                .setClaims(claims)
	                .setSubject(email)
	                .setIssuedAt(new Date(System.currentTimeMillis()))
	                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
	                .signWith(key, SignatureAlgorithm.HS256)
	                .compact();
	    }

	    public Claims extractAllClaims(String token) {
	        return Jwts.parser()
	                .verifyWith(key)
	                .build()
	                .parseSignedClaims(token)
	                .getPayload();
	    }

	    public int extractUserId(String token) {
	        return extractAllClaims(token).get("userId", Integer.class);
	    }

	    public String extractEmail(String token) {
	        return extractAllClaims(token).getSubject();
	    }

	    public boolean isTokenExpired(String token) {
	        return extractAllClaims(token).getExpiration().before(new Date());
	    }

	    public boolean validateToken(String token) {
	        try {
	            return !isTokenExpired(token);
	        } catch (Exception e) {
	            return false;
	        }
	    }
	
}
