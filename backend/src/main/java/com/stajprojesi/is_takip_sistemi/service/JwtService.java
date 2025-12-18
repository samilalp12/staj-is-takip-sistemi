package com.stajprojesi.is_takip_sistemi.service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    // BU ANAHTAR ÇOK GİZLİ OLMALI! (Normalde application.properties'den okunur)
    // Şimdilik buraya uzun rastgele bir string yazıyoruz. 
    // Bu anahtar, token'ları imzalamak ve sahte olup olmadığını anlamak için kullanılır.
    private static final String SECRET_KEY = "burayasallamasyoncokuzunbirseyleryazmamizlazimguvenlikicin123456";

    // 1. Bir kullanıcı için Token üretme
    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, username);
    }

    // Token oluşturma mantığı
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject) // Token'ın sahibi kim? (Email veya Username)
                .setIssuedAt(new Date(System.currentTimeMillis())) // Ne zaman üretildi?
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // Ne zaman süresi biter? (24 Saat)
                .signWith(getSignKey(), SignatureAlgorithm.HS256) // İmzala
                .compact();
    }

    // 2. Token'dan kullanıcı adını (email) çıkarma
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Token'ın süresi dolmuş mu ve kullanıcı doğru mu kontrolü
    public boolean validateToken(String token, String username) {
        final String extractedUser = extractUsername(token);
        return (extractedUser.equals(username) && !isTokenExpired(token));
    }

    // Yardımcı metodlar
    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Key getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode("655468576D5A7134743777217A25432A462D4A614E645267556B587032733576"); // Base64 key
        // Not: Yukarıdaki SECRET_KEY yerine, aşağıda Base64 formatında gerçek bir key kullanmak daha iyidir.
        // Hata almamak için şimdilik hardcoded bir Hex/Base64 key veriyorum:
        return Keys.hmacShaKeyFor(keyBytes);
    }
}