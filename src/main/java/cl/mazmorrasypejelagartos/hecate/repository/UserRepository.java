package cl.mazmorrasypejelagartos.hecate.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.mazmorrasypejelagartos.hecate.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
