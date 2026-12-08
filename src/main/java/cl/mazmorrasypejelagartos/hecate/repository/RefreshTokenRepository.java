package cl.mazmorrasypejelagartos.hecate.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.mazmorrasypejelagartos.hecate.model.RefreshToken;
import cl.mazmorrasypejelagartos.hecate.model.User;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    Optional<RefreshToken> findByUser(User user);

    void deleteByUser(User user);

}
