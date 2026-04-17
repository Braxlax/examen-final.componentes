package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.UsuarioRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.UsuarioResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Rol;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Usuario;
import pe.edu.idat.gestion.ms.ms_biblioteca.mapper.UsuarioMapper;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.RolRepository;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.UsuarioRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor

public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> findAll() {
        return usuarioMapper.toResponseList(usuarioRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDto findById(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return usuarioMapper.toResponse(usuario);
    }

    @Override
    @Transactional
    public UsuarioResponseDto create(UsuarioRequestDto usuarioRequestDto) {
        log.info("Create USUARIO: {}", usuarioRequestDto);

        Usuario usuario = usuarioMapper.toEntity(usuarioRequestDto);

        // Encriptar password
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        Rol rol = rolRepository.findById(usuarioRequestDto.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        usuario.setRol(rol);

        usuario.setEstado(1);
        usuario.setFechaCreacion(LocalDate.now());

        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }


    @Override
    @Transactional
    public UsuarioResponseDto update(Long idUsuario, UsuarioRequestDto usuarioRequestDto) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuarioMapper.updateFromRequest(usuarioRequestDto, usuario);

        //  Encriptar password
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        Rol rol = rolRepository.findById(usuarioRequestDto.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        usuario.setRol(rol);

        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public void delete(Long idUsuario) {
        if (!usuarioRepository.existsById(idUsuario)) {
            throw new RuntimeException("No existe el id del USUARIO");
        }
        usuarioRepository.deleteById(idUsuario);
    }


}
