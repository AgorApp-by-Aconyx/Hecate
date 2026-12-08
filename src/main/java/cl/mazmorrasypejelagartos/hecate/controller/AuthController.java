package cl.mazmorrasypejelagartos.hecate.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.mazmorrasypejelagartos.hecate.dto.auth.AuthResponse;
import cl.mazmorrasypejelagartos.hecate.dto.auth.LoginRequest;
import cl.mazmorrasypejelagartos.hecate.dto.auth.MessageResponse;
import cl.mazmorrasypejelagartos.hecate.dto.auth.RefreshTokenRequest;
import cl.mazmorrasypejelagartos.hecate.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping ("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(authService.refreshToken(request));
    }

    @PostMapping ("/logout")
    public ResponseEntity<MessageResponse> logout(@Valid @RequestBody RefreshTokenRequest request) {
        authService.logout(request);
        return ResponseEntity.ok(new MessageResponse("Sesión cerrada y refresh token revocado correctamente"));
    }

}
