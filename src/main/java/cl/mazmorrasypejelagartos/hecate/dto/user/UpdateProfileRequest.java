package cl.mazmorrasypejelagartos.hecate.dto.user;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateProfileRequest {

    @Size(min = 1, max = 16)
    private String firstName;

    @Size(min = 1, max = 32)
    private String lastName;

    @Size(max = 16)
    private String displayName;

    @Size(max = 16)
    private String preferredTheme;

}