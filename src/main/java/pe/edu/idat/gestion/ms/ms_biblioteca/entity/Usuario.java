package pe.edu.idat.gestion.ms.ms_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "USUARIO", schema = "bd_biblioteca")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuario")
    @SequenceGenerator(name = "seq_usuario", sequenceName = "seq_usuario", allocationSize = 1)
    @Column(name = "IDUSUARIO")
    private Long idUsuario;

    @Column(name = "USERNAME", nullable = false, length = 100)
    private String username;

    @Column(name = "PASSWORD", nullable = false, length = 100)
    private String password;

    @Column(name = "EMAIL", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "ESTADO")
    private Integer estado;

    @ManyToOne
    @JoinColumn(name = "ROL_IDROL", nullable = false)
    private Rol rol;

    @Column(name = "FECHA_CREACION")
    private LocalDate fechaCreacion;


}
