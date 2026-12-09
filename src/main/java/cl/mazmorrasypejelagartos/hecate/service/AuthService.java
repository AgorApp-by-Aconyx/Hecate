package cl.mazmorrasypejelagartos.hecate.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.mazmorrasypejelagartos.hecate.dto.auth.AuthResponse;
import cl.mazmorrasypejelagartos.hecate.dto.auth.LoginRequest;
import cl.mazmorrasypejelagartos.hecate.dto.auth.RefreshTokenRequest;
import cl.mazmorrasypejelagartos.hecate.model.RefreshToken;
import cl.mazmorrasypejelagartos.hecate.model.User;
import cl.mazmorrasypejelagartos.hecate.repository.UserRepository;
import cl.mazmorrasypejelagartos.hecate.security.JwtService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    @Transactional
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String accessToken = jwtService.generateToken(user);
        RefreshToken refreshToken = refreshTokenService.getOrCreateRefreshToken(user);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken.getToken())
                .email(user.getEmail())
                .role(user.getRole().name())
                .firstName(user.getFirstName())
                .preferredTheme(user.getPreferredTheme().name())
                .build();
    }

    @Transactional(readOnly = true)
    public AuthResponse refreshToken(RefreshTokenRequest request) {
        RefreshToken refreshToken = refreshTokenService.verifyValidity(request.getRefreshToken());
        User user = refreshToken.getUser();
        String newAccessToken = jwtService.generateToken(user);

        // Returns the same refresh token reusable until it's expiration
        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshToken.getToken())
                .email(user.getEmail())
                .role(user.getRole().name())
                .firstName(user.getFirstName())
                .preferredTheme(user.getPreferredTheme().name())
                .build();
    }

    @Transactional
    public void logout(RefreshTokenRequest request) {
        refreshTokenService.revokeToken(request.getRefreshToken());
    }

}
