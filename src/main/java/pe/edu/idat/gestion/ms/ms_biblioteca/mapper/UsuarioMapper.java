package pe.edu.idat.gestion.ms.ms_biblioteca.mapper;

import org.mapstruct.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.UsuarioRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.UsuarioResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Usuario;

import java.util.List;

@Mapper(componentModel = "spring")

public interface UsuarioMapper {


    @Mapping(target = "rolNombre", source = "rol.nombre")
    UsuarioResponseDto toResponse(Usuario usuario);


    @Mapping(target = "idUsuario", ignore = true)
    @Mapping(target = "rol", ignore = true)
    Usuario toEntity(UsuarioRequestDto usuarioRequestDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "idUsuario", ignore = true)
    @Mapping(target = "rol", ignore = true)
    void updateFromRequest(UsuarioRequestDto usuarioRequestDto, @MappingTarget Usuario usuario);


    List<UsuarioResponseDto> toResponseList(List<Usuario> usuarios);

}
