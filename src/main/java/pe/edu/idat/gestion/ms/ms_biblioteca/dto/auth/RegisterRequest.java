package pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Clase para registrar un nuevo usuario")
public record RegisterRequest (

        @NotNull(message = "El username es obligatorio")
        @Size(min = 4, max = 20, message = "El usuario debe tener entre 4 y 20 caracteres")
        @Schema(example = "jperez")
        String username,

        @NotNull(message = "El password es obligatorio")
        @Size(min = 6, max = 20, message = "El password debe tener entre 6 y 20 caracteres")
        @Schema(example = "123456")
        String password,

        @NotNull(message = "El email es obligatorio")
        @Schema(example = "jperez@gmail.com")
        String email,

        @NotNull(message = "El rol es obligatorio")
        String rol
)

{
}
