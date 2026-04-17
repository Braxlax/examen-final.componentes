package pe.edu.idat.gestion.ms.ms_biblioteca.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "ROL", schema = "bd_biblioteca")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_rol")
    @SequenceGenerator(name = "seq_rol", sequenceName = "seq_rol", allocationSize = 1 )
    @Column(name = "IDROL")
    private Long idRol;

    @Column(name = "NOMBRE", nullable = false, length = 20)    //unique = solo se utilizaria si son valores unicos
    private String nombre;

    @Column(name = "ESTADO")
    private Integer estado;

    @OneToMany(mappedBy = "rol", fetch = FetchType.LAZY)
    private List<Usuario> usuarios;
}
