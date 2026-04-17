package pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response;

import lombok.*;

import java.time.LocalDate;

/*
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrestamoResponseDto {

    private Long idPrestamo;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private Integer estado;

    private String username;
    private String tituloLibro;
}
*/

public record PrestamoResponseDto(
        Long idPrestamo,
        LocalDate fechaPrestamo,
        LocalDate fechaDevolucion,
        Integer estado,
        String username,
        String tituloLibro
) {}
