package cl.mazmorrasypejelagartos.hecate.service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.mazmorrasypejelagartos.hecate.exception.TokenRefreshException;
import cl.mazmorrasypejelagartos.hecate.model.RefreshToken;
import cl.mazmorrasypejelagartos.hecate.model.User;
import cl.mazmorrasypejelagartos.hecate.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    @Value("${application.security.jwt.refresh-token.expiration}")
    private Long refreshTokenDurationMs;

    private final RefreshTokenRepository refreshTokenRepository;

    /**
     * Reuses a current and not revoked refresh token if it ecists for the user;
     * else it generates a new one.
     */
    @Transactional
    public RefreshToken getOrCreateRefreshToken(User user) {
        Optional<RefreshToken> existingOpt = refreshTokenRepository.findByUser(user);

        if (existingOpt.isPresent()) {
            RefreshToken existing = existingOpt.get();
            if (!existing.isRevoked() && !existing.isExpired()) {
                return existing;
            }
            // If it expired or was revoked, we update it in-place keeping the 1:1
            // relationship
            existing.setToken(UUID.randomUUID().toString());
            existing.setExpiryDate(Instant.now().plusMillis(refreshTokenDurationMs));
            existing.setRevoked(false);
            return refreshTokenRepository.save(existing);
        }

        RefreshToken newToken = RefreshToken.builder()
                .user(user)
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(refreshTokenDurationMs))
                .revoked(false)
                .build();
        return refreshTokenRepository.save(newToken);
    }

    @Transactional
    public RefreshToken verifyValidity(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
            .orElseThrow(() -> new TokenRefreshException("Refresh token not found in the data base"));

            if (refreshToken.isRevoked()) {
                throw new TokenRefreshException("The refresh token was revoked. Log in again");
            }

            if (refreshToken.isExpired()) {
                refreshTokenRepository.delete(refreshToken);
                throw new TokenRefreshException("The refresh token has expired. Log in again");
            }

            return refreshToken;
    }

    @Transactional
    public void revokeToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new TokenRefreshException("Refresh token not found"));
        refreshToken.setRevoked(true);
        refreshTokenRepository.save(refreshToken);
    }

}
