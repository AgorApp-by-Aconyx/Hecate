package cl.mazmorrasypejelagartos.hecate.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cl.mazmorrasypejelagartos.hecate.dto.user.SignUpRequest;
import cl.mazmorrasypejelagartos.hecate.dto.user.UpdateRequest;
import cl.mazmorrasypejelagartos.hecate.dto.user.UserResponse;
import cl.mazmorrasypejelagartos.hecate.exception.ResourceNotFoundException;
import cl.mazmorrasypejelagartos.hecate.model.User;
import cl.mazmorrasypejelagartos.hecate.model.enums.Theme;
import cl.mazmorrasypejelagartos.hecate.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse signUp(SignUpRequest request) {

        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());

        if (existingUser.isPresent()) {
            // raise 409, duplicate email
        }

        User newUser = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .preferredTheme(resolveTheme(request.getPreferredTheme()))
                .build();

        User savedUser = userRepository.save(newUser);

        return UserResponse.builder()
                .email(savedUser.getEmail())
                .firstName(savedUser.getFirstName())
                .preferredTheme(savedUser.getPreferredTheme().name().toLowerCase())
                .build();
    }

    @Transactional
    public UserResponse update(UpdateRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Usuario no encontrado con correo: " + request.getEmail()));

        if (request.getFirstName() != null) {
            user.setFirstName(request.getFirstName());
        }
        if (request.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        if (request.getPreferredTheme() != null) {
            user.setPreferredTheme(resolveTheme(request.getPreferredTheme()));
        }

        return UserResponse.builder()
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .preferredTheme(user.getPreferredTheme().name().toLowerCase())
                .build();
    }

    private Theme resolveTheme(String rawTheme) {
        if (rawTheme.equalsIgnoreCase("light")) {
            return Theme.LIGHT;
        }
        if (rawTheme.equalsIgnoreCase("dark")) {
            return Theme.DARK;
        }
        return null;
    }

}
