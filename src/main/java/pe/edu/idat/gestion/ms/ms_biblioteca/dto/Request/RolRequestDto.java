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

public class RolRequestDto {

    @NotBlank(message = "El nombre es obligatorio")

    @Size(max = 20, message = "El nombre no debe superar los 20 caracteres")
    private String nombre;

}
