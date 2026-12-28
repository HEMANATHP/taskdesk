package com.taskdesk.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    private SecretKey getSigningKey(){
        byte[] KeyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(KeyBytes);
    }

    public String generateToken(String username){
        Date issuedAt = new Date();
        Date expiredAt = new Date(issuedAt.getTime()*1000*60*15);

        return Jwts.builder()
                .subject(username)
                .issuedAt(issuedAt)
                .expiration(expiredAt)
                .signWith(getSigningKey())
                .compact();
    }

    public String extractUsername(String token){
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    public boolean isTokenValid(String token , String username){
        final String extractedUsername = extractUsername(token);
        return extractedUsername.equals(username);
    }
}
