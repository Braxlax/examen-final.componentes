package pe.edu.idat.gestion.ms.ms_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "PRESTAMO", schema = "bd_biblioteca")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_prestamo")
    @SequenceGenerator(name = "seq_prestamo", sequenceName = "seq_prestamo", allocationSize = 1)
    @Column(name = "IDPRESTAMO")
    private Long idPrestamo;

    @Column(name = "FECHA_PRESTAMO", nullable = false)
    private LocalDate fechaPrestamo;

    @Column(name = "FECHA_DEVOLUCION")
    private LocalDate fechaDevolucion;

    @Column(name = "ESTADO")
    private Integer estado;

    @ManyToOne
    @JoinColumn(name = "USUARIO_IDUSUARIO", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "LIBRO_IDLIBRO", nullable = false)
    private Libro libro;

}
