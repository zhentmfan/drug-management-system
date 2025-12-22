package com.example.drug.common.utils;

import com.example.drug.domain.security.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtil {

    // 使用简单的字符串密钥，不进行Base64编解码
    private static final String SECRET_STRING = "drug-management-system-secret-key-2024-this-is-32-bytes-long!";
    private static final byte[] SECRET_BYTES = SECRET_STRING.getBytes(StandardCharsets.UTF_8);
    private static final Key SECRET_KEY = new SecretKeySpec(SECRET_BYTES, SignatureAlgorithm.HS256.getJcaName());

    private static final long EXPIRATION_TIME = 7 * 24 * 60 * 60 * 1000; // 7天

    public static String createToken(User user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("username", user.getUsername());

        Date now = new Date();
        Date expiration = new Date(now.getTime() + EXPIRATION_TIME);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(user.getUsername())
                .setIssuedAt(now)
                .setExpiration(expiration)
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public static String verifyToken(String token) {
        try {
            Jws<Claims> claimsJws = Jwts.parser()
                    .setSigningKey(SECRET_KEY)
                    .parseClaimsJws(token);

            Claims claims = claimsJws.getBody();

            // 检查是否快过期（最后1小时）
            Date expiration = claims.getExpiration();
            Date now = new Date();
            long diff = expiration.getTime() - now.getTime();

            if (diff > 0 && diff < 60 * 60 * 1000) {
                User user = new User();
                user.setId(claims.get("userId", Long.class));
                user.setUsername(claims.get("username", String.class));
                return createToken(user);
            }

            return token;
        } catch (Exception e) {
            // 使用System.err而不是e.printStackTrace()
            System.err.println("JWT验证失败: " + e.getMessage());
            return null;
        }
    }
}