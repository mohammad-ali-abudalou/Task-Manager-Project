package com.mohamad.task_manager.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    // مفتاح سري للتشفير (يجب أن يكون طويلاً)
    private static final String SECRET_KEY = "mySecCcijrCfZBuqDzBWp3qSrBEZCqBUfQVz4CWGHWF91iaEw";
    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // 1. توليد التوكن (التي تعمل لديك حالياً)
    public String generateToken(String email) {
        return Jwts.builder().subject(email).issuedAt(new Date(System.currentTimeMillis())).expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 ساعات
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // 2. الميثود الناقصة الأولى: استخراج الإيميل من التوكن
    public String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // 3. الميثود الناقصة الثانية: التحقق من صحة التوكن
    public boolean validateToken(String token, String email) {
        final String extractedEmail = extractEmail(token);
        return (extractedEmail.equals(email) && !isTokenExpired(token));
    }

    // دالة مساعدة للتحقق من انتهاء الصلاحية
    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    // دالة عامة لاستخراج أي معلومة من التوكن
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = Jwts.parser()
                .setSigningKey(key)
                .build().parseSignedClaims(token).getPayload();
        return claimsResolver.apply(claims);
    }
}