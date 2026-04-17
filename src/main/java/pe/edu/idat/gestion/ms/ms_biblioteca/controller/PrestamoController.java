package pe.edu.idat.gestion.ms.ms_biblioteca.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.PrestamoRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.ApiResponse;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.PrestamoResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.service.impl.PrestamoService;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/prestamos")

public class PrestamoController {

    private final PrestamoService prestamoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PrestamoResponseDto>>> findAll() {
        return ResponseEntity.ok(
                ApiResponse.ok("Lista de préstamos", prestamoService.findAll())
        );
    }

    @GetMapping("/{idPrestamo}")
    public ResponseEntity<ApiResponse<PrestamoResponseDto>> findById(@PathVariable Long idPrestamo) {
        return ResponseEntity.ok(
                ApiResponse.ok("Préstamo encontrado", prestamoService.findById(idPrestamo))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PrestamoResponseDto>> create(
            @Valid @RequestBody PrestamoRequestDto dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.ok("Se ha creado el préstamo", prestamoService.create(dto))
                );
    }

    @PutMapping("/{idPrestamo}")
    public ResponseEntity<ApiResponse<PrestamoResponseDto>> update(
            @PathVariable Long idPrestamo,
            @Valid @RequestBody PrestamoRequestDto dto) {

        return ResponseEntity.ok(
                ApiResponse.ok("Préstamo actualizado", prestamoService.update(idPrestamo, dto))
        );
    }

    @DeleteMapping("/{idPrestamo}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long idPrestamo) {

        prestamoService.delete(idPrestamo);

        return ResponseEntity.ok(
                ApiResponse.ok("Préstamo eliminado", null)
        );
    }
}
