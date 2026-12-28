package com.taskdesk.service;

import com.taskdesk.model.RefreshToken;
import com.taskdesk.repository.RefreshTokenRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${app.jwt.refresh-expiration-days:7}")
    private long expirationDate;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    public RefreshToken createRefreshToken(String username){
        RefreshToken refreshToken = new RefreshToken();

        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setUsername(username);
        refreshToken.setExpiryDate(Instant.now().plus(expirationDate, ChronoUnit.DAYS));
        refreshToken.setRevoked(false);

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyRefreshToken(String token){
        RefreshToken storedToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(()-> new IllegalArgumentException("Refresh Token not found"));

        if(storedToken.isRevoked()){
            throw new IllegalArgumentException("Refresh token has been revoked");
        }
        if(storedToken.getExpiryDate().isBefore(Instant.now())){
            refreshTokenRepository.delete(storedToken);
            throw new IllegalArgumentException("Refresh Token got Expired");
        }

        return storedToken;
    }

    @Transactional
    public RefreshToken rotateRefreshToken(String token){
        RefreshToken oldToken = verifyRefreshToken(token);
        oldToken.setRevoked(true);
        refreshTokenRepository.save(oldToken);
        return createRefreshToken(oldToken.getUsername());
    }
}
