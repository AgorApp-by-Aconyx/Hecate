package cl.mazmorrasypejelagartos.hecate.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.mazmorrasypejelagartos.hecate.dto.user.SignUpRequest;
import cl.mazmorrasypejelagartos.hecate.dto.user.UpdateRequest;
import cl.mazmorrasypejelagartos.hecate.dto.user.UserResponse;
import cl.mazmorrasypejelagartos.hecate.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<UserResponse> signUp(@Valid @RequestBody SignUpRequest request) {
        UserResponse created = userService.signUp(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/update")
    public ResponseEntity<UserResponse> update(@Valid @RequestBody UpdateRequest request) {
        return ResponseEntity.ok(userService.update(request));
    }

}
