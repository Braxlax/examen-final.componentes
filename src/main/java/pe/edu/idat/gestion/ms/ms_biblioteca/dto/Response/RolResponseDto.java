package pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response;

import lombok.*;

/*
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
 */

public record RolResponseDto (
    Long idRol,
    String nombre,
    Integer estado
)
{}



    /*
    private Long idRol;
    private String nombre;
    private Integer estado;
     */

