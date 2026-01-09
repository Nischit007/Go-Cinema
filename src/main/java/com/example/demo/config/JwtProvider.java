package com.example.demo.config;

import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.crypto.SecretKey;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

public class JwtProvider {

    private static final SecretKey key =
            Keys.hmacShaKeyFor(JwtConstant.SCREATE_KEY.getBytes());

    private static final long EXPIRATION_TIME = 86400000; 

    public static String generateToken(Authentication auth, Long userId) {

        String roles = populateAuthorities(auth.getAuthorities());

        return Jwts.builder()
                .setSubject(auth.getName())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .claim("userId", userId)
                .claim("roles", roles)
                .signWith(key)
                .compact();
    }

    // ================= PARSE CLAIMS =================
    private static Claims getClaims(String token) {
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public static String getEmailFromToken(String token) {
        return getClaims(token).getSubject();
    }

    public static Long getUserIdFromToken(String token) {
        return getClaims(token).get("userId", Long.class);
    }

    public static String getRolesFromToken(String token) {
        return getClaims(token).get("roles", String.class);
    }

    private static String populateAuthorities(
            Collection<? extends GrantedAuthority> authorities) {

        Set<String> roles = new HashSet<>();
        for (GrantedAuthority ga : authorities) {
            roles.add(ga.getAuthority());
        }
        return String.join(",", roles);
    }
}
