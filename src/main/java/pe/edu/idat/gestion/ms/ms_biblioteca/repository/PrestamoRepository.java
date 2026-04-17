package pe.edu.idat.gestion.ms.ms_biblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Prestamo;
import pe.edu.idat.gestion.ms.ms_biblioteca.entity.Rol;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long>{
}
