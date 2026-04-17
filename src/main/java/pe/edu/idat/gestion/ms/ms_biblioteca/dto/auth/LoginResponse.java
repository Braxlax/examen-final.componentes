package pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Informacion del login con el token JWT")
public record LoginResponse(

        @Schema(description = "Token JWT Bearer")
        String token,

        @Schema(description = "Bearer")
        String tipo,

        @Schema(description = "jperez")
        String username,

        @Schema(description = "Rol de usuario")
        String rol,

        @Schema(description = "Tiempo de expiracion en milisegundos", example = "86400000")
        long expiracionms
)
{ }
