package pe.edu.idat.gestion.ms.ms_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Query("SELECT u FROM Usuario u WHERE UPPER(u.username) LIKE UPPER(CONCAT('%', :username, '%'))")
    List<Usuario>findByUsernameContaining(@Param("username") String username);


    Optional<Usuario> findByUsername(String username);


    Optional<Usuario> findByEmail(String email);


    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
