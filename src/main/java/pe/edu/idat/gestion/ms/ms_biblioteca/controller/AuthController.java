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
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth.LoginRequest;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth.LoginResponse;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth.RegisterRequest;
import pe.edu.idat.gestion.ms.ms_biblioteca.service.impl.AuthServiceImpl;
import pe.edu.idat.gestion.ms.ms_biblioteca.service.impl.UsuarioService;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")

public class AuthController {

    private final AuthServiceImpl authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {

        return ResponseEntity.ok(ApiResponse.ok(authService.login(loginRequest)));

    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UsuarioResponseDto>> register(@Valid @RequestBody RegisterRequest registerRequest) {

        return ResponseEntity.ok(ApiResponse.ok("Usuario registrado exitosamente", authService.register(registerRequest)));

    }

}
