package com.intellilearn.intellilearn.Utils;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;


import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
public class JwtUtil {


    // private final SecretKey SECRET_KEY;
    //
    // @Autowired
    // public JwtUtil(SecretKey secretKey) {
    //     this.SECRET_KEY = secretKey;
    // }
    //
    // public Integer extractUserId(String token) {
    //     Claims claims = Jwts.parserBuilder()
    //             .setSigningKey(SECRET_KEY)
    //             .build()
    //             .parseClaimsJws(token)
    //             .getBody();
    //
    //     return (Integer) claims.get("id");
    // }

    private static final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256); // 生成一个合适的密钥

    public String generateToken(Map<String, Object> claims) {
        return Jwts.builder().setClaims(claims).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 令牌有效期为 1 天
                .signWith(SECRET_KEY) // 使用生成的安全密钥
                .compact();
    }

    public Claims parseToken(String token) {
        return Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody();
    }
}