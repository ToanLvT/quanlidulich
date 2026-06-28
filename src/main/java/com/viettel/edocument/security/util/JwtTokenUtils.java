package com.viettel.edocument.security.util;

import com.viettel.edocument.modules.auth.api.models.accounts.UserData;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.SecureRandom;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
@RequiredArgsConstructor
public class JwtTokenUtils {

    @Value("${jwt.expiration}")
    private int expiration;

    @Value("${jwt.exp_refresh_token}")
    private int exp_refresh_token;

    @Value("${jwt.secretKey}")
    private String secretKey;

    // lấy thông tin expiration
    public String getExpiration() {
        return String.valueOf(expiration);
    }

    /**
     * Tạo Access Token
     */
    public String generateToken(UserData user, String[] roles, String[] permissions) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("username", user.getUserName());
        claims.put("roles", roles);
        claims.put("permissions", permissions);

        return Jwts.builder()
                .claims(claims)
                .subject(user.getUserName())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration * 1000L))
                .signWith(getSignInKey())
                .compact();
    }

    /**
     * Tạo Refresh Token
     */
    public String generateRefreshToken(UserData user) {
        return Jwts.builder()
                .subject(user.getUserName())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + exp_refresh_token * 1000L))
                .signWith(getSignInKey())
                .compact();
    }

    /**
     * Lấy SecretKey từ secretKey (Base64)
     */
    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Hàm sinh secret key ngẫu nhiên (dùng 1 lần để tạo secret trong application.properties)
     */
    private String generateSecretKey() {
        SecureRandom random = new SecureRandom();
        byte[] keyBytes = new byte[32]; // 256-bit
        random.nextBytes(keyBytes);
        return Encoders.BASE64.encode(keyBytes);
    }

    /**
     * Parse token và lấy tất cả Claims (phiên bản mới JJWT 0.13.0)
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignInKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /**
     * Extract một claim bất kỳ
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = this.extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Kiểm tra token hết hạn
     */
    public boolean isTokenExpired(String token) {
        Date expirationDate = this.extractClaim(token, Claims::getExpiration);
        return expirationDate.before(new Date());
    }

    /**
     * Lấy username từ token
     */
    public String extractUserName(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Validate token
     */
    public boolean validateToken(String token, UserDetails userDetails) {
        final String userName = extractUserName(token);
        return (userName.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }
}