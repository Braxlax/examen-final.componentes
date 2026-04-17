package pe.edu.idat.gestion.ms.ms_biblioteca.controller;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.UsuarioRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.ApiResponse;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.UsuarioResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.service.impl.UsuarioService;

import java.util.List;

@Slf4j
//@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/usuarios")
//@SecurityRequirement(name = "bearerAuth")

public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UsuarioResponseDto>>> findAll() {
        return ResponseEntity.ok(
                ApiResponse.ok("Lista de usuarios", usuarioService.findAll())
        );
    }

    @GetMapping("/{idUsuario}")
    public ResponseEntity<ApiResponse<UsuarioResponseDto>> findById(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(
                ApiResponse.ok("Usuario encontrado", usuarioService.findById(idUsuario))
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UsuarioResponseDto>> create(
            @Valid @RequestBody UsuarioRequestDto usuarioRequestDto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        ApiResponse.ok("Se ha creado el usuario", usuarioService.create(usuarioRequestDto))
                );
    }

    @PutMapping("/{idUsuario}")
    public ResponseEntity<ApiResponse<UsuarioResponseDto>> update(
            @PathVariable Long idUsuario,
            @Valid @RequestBody UsuarioRequestDto usuarioRequestDto) {

        return ResponseEntity.ok(
                ApiResponse.ok("Usuario actualizado", usuarioService.update(idUsuario, usuarioRequestDto))
        );
    }

    @DeleteMapping("/{idUsuario}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long idUsuario) {

        usuarioService.delete(idUsuario);

        return ResponseEntity.ok(
                ApiResponse.ok("Usuario eliminado", null)
        );
    }


}
