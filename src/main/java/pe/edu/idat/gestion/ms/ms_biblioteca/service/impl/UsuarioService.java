package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.UsuarioRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.UsuarioResponseDto;

import java.util.List;

public interface UsuarioService {

    List<UsuarioResponseDto> findAll();
    UsuarioResponseDto findById(Long idUsuario);
    UsuarioResponseDto create(UsuarioRequestDto usuarioRequestDto);
    UsuarioResponseDto update(Long idUsuario, UsuarioRequestDto usuarioRequestDto);
    void delete(Long idUsuario);

}
