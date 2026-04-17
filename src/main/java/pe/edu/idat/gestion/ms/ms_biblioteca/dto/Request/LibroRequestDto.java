package pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class LibroRequestDto {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no debe superar los 100 caracteres")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 100, message = "El autor no debe superar los 100 caracteres")
    private String autor;

    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private BigDecimal stock;


}
