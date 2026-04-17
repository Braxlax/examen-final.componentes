package pe.edu.idat.gestion.ms.ms_biblioteca.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.LibroRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.ApiResponse;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.LibroResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.service.impl.LibroService;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroService libroService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<LibroResponseDto>>> findAll() {

        return ResponseEntity.ok(
                ApiResponse.ok("Lista de libros", libroService.findAll())
        );
    }

    @GetMapping("/{idLibro}")
    public ResponseEntity<ApiResponse<LibroResponseDto>> findById(@PathVariable Long idLibro) {

        return ResponseEntity.ok(
                ApiResponse.ok("Libro encontrado", libroService.findById(idLibro))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LibroResponseDto>> create(@Valid @RequestBody LibroRequestDto libroRequestDto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.ok("Se ha creado el libro", libroService.create(libroRequestDto))
                );
    }

    @PutMapping("/{idLibro}")
    public ResponseEntity<ApiResponse<LibroResponseDto>> update(
            @PathVariable Long idLibro,
            @Valid @RequestBody LibroRequestDto libroRequestDto) {

        return ResponseEntity.ok(
                ApiResponse.ok("Libro actualizado", libroService.update(idLibro, libroRequestDto))
        );
    }


    @DeleteMapping("/{idLibro}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long idLibro) {

        libroService.delete(idLibro);

        return ResponseEntity.ok(
                ApiResponse.ok("Libro eliminado", null)
        );
    }

}
