package pe.edu.idat.gestion.ms.ms_biblioteca.mapper;
import org.mapstruct.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.PrestamoRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.PrestamoResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Prestamo;

import java.util.List;

@Mapper(componentModel = "spring")

public interface PrestamoMapper {

    @Mapping(target = "idPrestamo", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "libro", ignore = true)
    @Mapping(target = "estado", ignore = true)
    Prestamo toEntity(PrestamoRequestDto prestamoRequestDto);

    @Mapping(target = "username", source = "usuario.username")
    @Mapping(target = "tituloLibro", source = "libro.titulo")
    PrestamoResponseDto toResponse(Prestamo prestamo);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "idPrestamo", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "libro", ignore = true)
    @Mapping(target = "estado", ignore = true)
    void updateFromRequest(PrestamoRequestDto dto, @MappingTarget Prestamo prestamo);

    List<PrestamoResponseDto> toResponseList(List<Prestamo> prestamos);

}
