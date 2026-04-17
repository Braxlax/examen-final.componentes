package pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class UsuarioRequestDto {

    @NotBlank(message = "El username es obligatorio")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String username;

    @NotBlank(message = "El password es obligatorio")
    @Size(max = 100, message = "Máximo 100 caracteres")
    private String password;

    @NotBlank(message = "El email es obligatorio")
    @Size(max = 100)
    private String email;

    @NotNull(message = "El rol es obligatorio")
    private Long rolId;
}
