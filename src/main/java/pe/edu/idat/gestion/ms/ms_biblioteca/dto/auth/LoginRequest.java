package pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;


@Schema(description = "Credenciales de acceso")
public record LoginRequest (

        @NotBlank(message = "El usuario es obligatorio")
        @Schema(example = "admin")
        String username,

        @NotBlank(message = "la contraseña es obligatorio")
        @Schema(example = "xxxxx")
        String password


)
{ }
