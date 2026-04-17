package pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/*
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LibroResponseDto {

    private Long idLibro;
    private String titulo;
    private String autor;
    private BigDecimal stock;
    private Integer estado;
    private LocalDate fechaCreacion;

}
*/

public record LibroResponseDto(
        Long idLibro,
        String titulo,
        String autor,
        BigDecimal stock,
        Integer estado,
        LocalDate fechaCreacion
) {}