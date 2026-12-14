package com.hxl.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
public class JWTUtils {
    @Value("${jwt.secret}")
    private String secret;

    public String createToken(Map<String, Object> claims) {
        Date expiration = new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24);

        String token = Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .signWith(SignatureAlgorithm.HS256, secret.getBytes())
                .setExpiration(expiration)
                .compact();

        System.out.println(token);
        return token;
    }

    public String createToken(Map<String, Object> claims, Date expiration) {
        String token = Jwts.builder()
                .setClaims(claims)
                .setIssuedAt(new Date())
                .signWith(SignatureAlgorithm.HS256, secret.getBytes())
                .setExpiration(expiration)
                .compact();

        System.out.println(token);
        return token;
    }

    public Map<String, Object> parseToken(String token) {
        Claims body = Jwts.parser()
                .setSigningKey(secret.getBytes())
                .parseClaimsJws(token)
                .getBody();

        System.out.println(body);
        return body;
    }
}
