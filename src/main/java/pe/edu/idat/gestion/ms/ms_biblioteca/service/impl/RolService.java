package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.RolRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.RolResponseDto;

import java.util.List;

public interface RolService {

    List<RolResponseDto> findAll();
    RolResponseDto findById(Long idRol);
    RolResponseDto create(RolRequestDto rolRequestDto);
    RolResponseDto update(Long idRol, RolRequestDto rolRequestDto);
    void delete(Long idRol);

}
