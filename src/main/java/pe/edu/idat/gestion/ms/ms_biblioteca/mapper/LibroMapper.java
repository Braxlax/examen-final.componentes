package pe.edu.idat.gestion.ms.ms_biblioteca.mapper;

import org.mapstruct.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.LibroRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.LibroResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Libro;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LibroMapper {

    @Mapping(target = "idLibro", ignore = true)
    Libro toEntity(LibroRequestDto libroRequestDto);

    @Mapping(target = "fechaCreacion", source = "fechaCreacion")
    LibroResponseDto toResponse(Libro libro);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "idLibro", ignore = true)
    void updateFromRequest(LibroRequestDto libroRequestDto, @MappingTarget Libro libro);

    List<LibroResponseDto> toResponseList(List<Libro> libros);
}