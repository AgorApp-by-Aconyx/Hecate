package cl.mazmorrasypejelagartos.hecate.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.mazmorrasypejelagartos.hecate.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

}
