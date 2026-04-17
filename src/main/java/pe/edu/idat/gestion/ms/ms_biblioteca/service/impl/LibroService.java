package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.LibroRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.LibroResponseDto;

import java.util.List;

public interface LibroService {

    List<LibroResponseDto> findAll();
    LibroResponseDto findById(Long idLibro);
    LibroResponseDto create(LibroRequestDto libroRequestDto);
    LibroResponseDto update(Long idLibro, LibroRequestDto libroRequestDto);
    void delete (Long idLibro);

}
