package cl.mazmorrasypejelagartos.hecate.dto.user;

import java.time.Instant;

import cl.mazmorrasypejelagartos.hecate.model.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserProfileResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String displayName;
    private String preferredTheme;
    private Role role;
    private Instant createdAt;
}
