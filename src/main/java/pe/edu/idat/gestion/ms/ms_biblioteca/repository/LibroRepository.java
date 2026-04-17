package pe.edu.idat.gestion.ms.ms_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Libro;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}
