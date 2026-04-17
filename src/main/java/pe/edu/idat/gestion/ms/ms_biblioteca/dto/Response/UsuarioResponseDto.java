package pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response;

import lombok.*;

/*
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDto {

    private Long idUsuario;
    private String username;
    private Integer estado;
    private String rolNombre;
}
*/

public record UsuarioResponseDto(
        Long idUsuario,
        String username,
        String email,
        Integer estado,
        String rolNombre
) {}
