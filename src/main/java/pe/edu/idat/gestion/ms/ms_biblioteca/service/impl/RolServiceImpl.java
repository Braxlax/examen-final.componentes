package pe.edu.idat.gestion.ms.ms_biblioteca.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Request.RolRequestDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.dto.Response.RolResponseDto;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Rol;
import pe.edu.idat.gestion.ms.ms_biblioteca.mapper.RolMapper;
import pe.edu.idat.gestion.ms.ms_biblioteca.repository.RolRepository;

import java.util.List;
@Service
//@RequiredArgsConstructor
@Slf4j

public class RolServiceImpl implements RolService{

    private final RolMapper rolMapper;
    private final RolRepository rolRepository;


    public RolServiceImpl(RolMapper rolMapper, RolRepository rolRepository) {

        this.rolMapper = rolMapper;
        this.rolRepository = rolRepository;

    }

    @Override
    @Transactional
    public List<RolResponseDto> findAll() {
        return rolMapper.toResponseList(rolRepository.findAll());

    }

    @Override
    @Transactional (readOnly = true)
    public RolResponseDto findById(Long idRol) {
        Rol rol = rolRepository.findById(Long.parseLong(idRol.toString()))
                .orElseThrow( () -> new RuntimeException("Error al buscar ROL"));
        return rolMapper.toResponse(rol);
    }

    @Transactional
    @Override
    public RolResponseDto create(RolRequestDto rolRequestDto) {
        log.info("Create ROL: {}", rolRequestDto);

        Rol rol = rolMapper.toEntity(rolRequestDto);
        rol.setEstado(1);

        return rolMapper.toResponse(rolRepository.save(rol));

    }

    @Override
    @Transactional
    public RolResponseDto update(Long idRol, RolRequestDto rolRequestDto) {
        Rol rol = rolRepository.findById(Long.parseLong(idRol.toString()))
                .orElseThrow( () -> new RuntimeException("Error al buscar el Rol"));
        log.info("Update ROL: {}", rolRequestDto);
        rolMapper.updateFromRequest(rolRequestDto, rol);
        return rolMapper.toResponse(rolRepository.save(rol));
    }

    @Override
    @Transactional
    public void delete(Long idRol) {
        log.info("DELETE ROL: {}", idRol);
        if(!rolRepository.existsById(Long.parseLong(idRol.toString()))) {
            throw new RuntimeException("No existe el id del ROL");
        }
        rolRepository.deleteById(Long.parseLong(idRol.toString()));
    }
}
