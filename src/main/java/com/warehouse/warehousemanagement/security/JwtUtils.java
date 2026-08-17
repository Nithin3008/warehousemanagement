package com.warehouse.warehousemanagement.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtUtils {

    @Value("${jwt.expiration}")
    private long expiration;

    @Value("${jwt.secret}")
    private String secretKey;

    private SecretKey getSigninKey(String secret){
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
    }

    public String generateToken(String email){
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+expiration))
                .signWith(getSigninKey(secretKey))
                .compact();
    }

    public String extractUsername(String token){
        Claims claims = Jwts.parser().verifyWith(getSigninKey(secretKey)).build().parseSignedClaims(token).getPayload();
        return claims.getSubject();
    }

    public boolean isTokenExpired(String token)  {
        Claims claims = Jwts.parser().verifyWith(getSigninKey(secretKey)).build().parseSignedClaims(token).getPayload();
        Date expiry = claims.getExpiration();
        return expiry.before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails){
        boolean verifyUserName = extractUsername(token).equals(userDetails.getUsername());
        return verifyUserName && !isTokenExpired(token);
    }
}
