package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.PrestamoRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.PrestamoResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Libro;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Prestamo;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Usuario;
import pe.edu.idat.gestion.ms.ms_biblioteca.mapper.PrestamoMapper;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.LibroRepository;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.PrestamoRepository;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.UsuarioRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j

public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final PrestamoMapper prestamoMapper;
    private final UsuarioRepository usuarioRepository;
    private final LibroRepository libroRepository;

    @Override
    @Transactional
    public List<PrestamoResponseDto> findAll() {
        return prestamoMapper.toResponseList(prestamoRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public PrestamoResponseDto findById(Long idPrestamo) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));
        return prestamoMapper.toResponse(prestamo);
    }

    @Override
    @Transactional
    public PrestamoResponseDto create(PrestamoRequestDto dto) {

        Prestamo prestamo = prestamoMapper.toEntity(dto);


        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));


        Libro libro = libroRepository.findById(dto.getLibroId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));


        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);


        prestamo.setEstado(1);

        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    @Override
    @Transactional
    public PrestamoResponseDto update(Long idPrestamo, PrestamoRequestDto dto) {

        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamoMapper.updateFromRequest(dto, prestamo);


        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Libro libro = libroRepository.findById(dto.getLibroId())
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);

        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    @Override
    @Transactional
    public void delete(Long idPrestamo) {
        if (!prestamoRepository.existsById(idPrestamo)) {
            throw new RuntimeException("No existe el préstamo");
        }
        prestamoRepository.deleteById(idPrestamo);
    }

}
