package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth.LoginRequest;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth.LoginResponse;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.auth.RegisterRequest;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.UsuarioResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Rol;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Usuario;
import pe.edu.idat.gestion.ms.ms_biblioteca.exception.ResourceConflictException;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.RolRepository;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.UsuarioRepository;
import pe.edu.idat.gestion.ms.ms_biblioteca.security.JwtService;
import pe.edu.idat.gestion.ms.ms_biblioteca.security.UserDetailsImpl;
import pe.edu.idat.gestion.ms.ms_biblioteca.security.UserDetailsServiceImpl;

@Slf4j
@Service
@RequiredArgsConstructor


public class AuthServiceImpl {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final JwtService jwtService;

    // Registro
    @Transactional
    public UsuarioResponseDto register(RegisterRequest request) {

        if (usuarioRepository.existsByUsername(request.username())) {
            throw new ResourceConflictException("El username ya existe");
        }

        Rol rol = rolRepository.findByNombre(request.rol().toUpperCase())
                .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));

        Usuario usuario = Usuario.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .email(request.email())
                .rol(rol)
                .estado(1)
                .build();

        Usuario save = usuarioRepository.save(usuario);

        log.info("Usuario registrado: {}", save.getIdUsuario());

        return toUsuarioResponse(save);
    }

    // Convertir a DTO
    private UsuarioResponseDto toUsuarioResponse(Usuario usuario) {
        return new UsuarioResponseDto(
                usuario.getIdUsuario(),
                usuario.getUsername(),
                usuario.getEmail(),
                usuario.getEstado(),
                usuario.getRol().getNombre()
        );
    }

    // Login
    public LoginResponse login(LoginRequest request) {

        // 1. Autenticación de credenciales (lanza BadCredentialsException)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        // 2. Obtener datos del usuario autenticado
        UserDetailsImpl userDetails =
                (UserDetailsImpl) userDetailsService.loadUserByUsername(request.username());

        // 3. Extraer rol del usuario
        String rol = userDetails.getUsuario().getRol().getNombre();

        // 4. Generar el JWT
        String token = jwtService.generateToken(userDetails);

        log.info("Login usuario: {}", request.username());

        return new LoginResponse(
                token,
                "Bearer",
                request.username(),
                rol,
                jwtService.getExpirationms()
        );
    }



}
