package cl.mazmorrasypejelagartos.hecate.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "El correo es requerido")
    @Email(message = "Debe ser una dirección de correo válida")
    @Size(max = 64)
    private String email;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 8, max = 32, message = "La contraseña debe tener entre 8 y 32 caracteres")
    private String password;

    @NotBlank(message = "El nombre es requerido")
    @Size(max = 16)
    private String firstName;

    @NotBlank(message = "Los apellidos son requeridos")
    @Size(max = 32)
    private String lastName;

}