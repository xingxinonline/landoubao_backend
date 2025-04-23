package com.landoubao.common.util;

import io.jsonwebtoken.*;
import java.util.Date;

public class JwtUtil {

    private static final String SECRET = "uq8tJzZf3nN5DlPwR1yCK9vGmBQXiOeLk2cSxV6oAh0=";
    private static final long EXPIRATION = 1000 * 60 * 60 * 24 * 7L; // 7天

    public static String generateToken(Long userId) {
        return Jwts.builder()
                .setSubject(userId.toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public static Long parseToken(String token) {
        Claims claims = Jwts.parser()
                .setSigningKey(SECRET)
                .parseClaimsJws(token.replace("Bearer ", ""))
                .getBody();

        return Long.parseLong(claims.getSubject());
    }
}
