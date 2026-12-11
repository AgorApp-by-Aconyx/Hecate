package cl.mazmorrasypejelagartos.hecate.dto.user;

import lombok.Data;

@Data
public class UpdateRequest {

    private String email;
    private String password;
    private String firstName;
    private String preferredTheme;

}
