package pe.edu.idat.gestion.ms.ms_biblioteca.mapper;

import org.mapstruct.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.RolRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.RolResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Rol;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RolMapper {

    @Mapping(target = "idRol", ignore = true)
    Rol toEntity(RolRequestDto rolRequestDto);

    RolResponseDto toResponse(Rol rol);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "idRol", ignore = true)
    void updateFromRequest(RolRequestDto rolRequestDto, @MappingTarget Rol rol);

    List<RolResponseDto> toResponseList(List<Rol> rols);
}
