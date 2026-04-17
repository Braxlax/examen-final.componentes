package pe.edu.idat.gestion.ms.ms_biblioteca.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.RolRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.ApiResponse;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.RolResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.RolRepository;
import pe.edu.idat.gestion.ms.ms_biblioteca.service.impl.RolService;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/rols")
public class RolController {

    private final RolService rolService;

    /*@GetMapping
    public ResponseEntity<List<RolResponseDto>> findAll() {

        return ResponseEntity.ok(rolService.findAll());
    }
     */

    @GetMapping
    public ResponseEntity<ApiResponse<List<RolResponseDto>>> findAll() {

        return ResponseEntity.ok(ApiResponse.ok( rolService.findAll() ));

    }

    @GetMapping("/{idRol}")
    public ResponseEntity< ApiResponse< RolResponseDto>> findById(@PathVariable Long idRol) {

        return ResponseEntity.ok(ApiResponse.ok( rolService.findById(idRol)) );

    }
    @PostMapping
    public ResponseEntity<ApiResponse<RolResponseDto>> create(@Valid @RequestBody RolRequestDto rolRequestDto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Se ha creado el rol", rolService.create(rolRequestDto) ));

    }

    @PutMapping("/{idRol}")
    public ResponseEntity<ApiResponse<RolResponseDto>> update(
            @PathVariable Long idRol,
            @Valid @RequestBody RolRequestDto rolRequestDto) {

        return ResponseEntity.ok(
                ApiResponse.ok("Rol actualizado", rolService.update(idRol, rolRequestDto))
        );
    }

    @DeleteMapping("/{idRol}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long idRol) {

        rolService.delete(idRol);

        return ResponseEntity.ok(
                ApiResponse.ok("Rol eliminado", null)
        );
    }
}
