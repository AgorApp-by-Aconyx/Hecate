package cl.mazmorrasypejelagartos.hecate.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import cl.mazmorrasypejelagartos.hecate.model.User;
import cl.mazmorrasypejelagartos.hecate.model.enums.AccountStatus;
import cl.mazmorrasypejelagartos.hecate.model.enums.Role;
import cl.mazmorrasypejelagartos.hecate.model.enums.Theme;
import cl.mazmorrasypejelagartos.hecate.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@Component 
@RequiredArgsConstructor 
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override 
    @Transactional 
    public void run(String... args) {
        loadStarterUsers();
    }

    private void loadStarterUsers() {
        if (userRepository.count() > 0) {
            return;
        }

        User admin = User.builder()
                .firstName("Felipe")
                .email("contacto@mazmorrasypejelagartos.cl")
                .password(passwordEncoder.encode("1qazxsw2"))
                .role(Role.ROLE_ADMIN)
                .preferredTheme(Theme.LIGHT)
                .accountStatus(AccountStatus.ACTIVE)
                .build();
        
        userRepository.saveAll(List.of(admin));
        log.info("Usuarios de prueba cargados en PostgreSQL");
    }

}
