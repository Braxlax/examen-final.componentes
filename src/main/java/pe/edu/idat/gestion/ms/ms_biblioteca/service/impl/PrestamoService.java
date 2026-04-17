package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.PrestamoRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.PrestamoResponseDto;

import java.util.List;
public interface PrestamoService {

    List<PrestamoResponseDto> findAll();

    PrestamoResponseDto findById(Long idPrestamo);

    PrestamoResponseDto create(PrestamoRequestDto prestamoRequestDto);

    PrestamoResponseDto update(Long idPrestamo, PrestamoRequestDto prestamoRequestDto);

    void delete(Long idPrestamo);
}
