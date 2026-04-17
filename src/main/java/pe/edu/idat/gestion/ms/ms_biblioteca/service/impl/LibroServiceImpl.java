package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.LibroRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.LibroResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Libro;
import pe.edu.idat.gestion.ms.ms_biblioteca.mapper.LibroMapper;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.LibroRepository;
import java.time.LocalDate;


import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LibroServiceImpl implements LibroService {

    private final LibroMapper libroMapper;
    private final LibroRepository libroRepository;

    @Override
    @Transactional
    public List<LibroResponseDto> findAll() {
        return libroMapper.toResponseList(libroRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public LibroResponseDto findById(Long idLibro) {
        Libro libro = libroRepository.findById(Long.parseLong(idLibro.toString()))
                .orElseThrow(() -> new RuntimeException("Error al buscar el LIBRO"));
        return libroMapper.toResponse(libro);
    }

    @Override
    @Transactional
    public LibroResponseDto create(LibroRequestDto libroRequestDto) {
        log.info("Create LIBRO: {}", libroRequestDto);
        Libro libro = libroMapper.toEntity(libroRequestDto);

        libro.setEstado(1);
        libro.setFechaCreacion(LocalDate.now());


        return libroMapper.toResponse(libroRepository.save(libro));
    }

    @Override
    @Transactional
    public LibroResponseDto update(Long idLibro, LibroRequestDto libroRequestDto) {
        Libro libro = libroRepository.findById(Long.parseLong(idLibro.toString()))
                .orElseThrow(() -> new RuntimeException("Error al buscar el LIBRO"));
        log.info("Update LIBRO: {}", libroRequestDto);
        libroMapper.updateFromRequest(libroRequestDto, libro);
        return libroMapper.toResponse(libroRepository.save(libro));
    }

    @Override
    @Transactional
    public void delete(Long idLibro) {
        log.info("DELETE LIBRO: {}", idLibro);
        if (!libroRepository.existsById(Long.parseLong(idLibro.toString()))) {
            throw new RuntimeException("No existe el id del LIBRO");
        }
        libroRepository.deleteById(Long.parseLong(idLibro.toString()));
    }
}
