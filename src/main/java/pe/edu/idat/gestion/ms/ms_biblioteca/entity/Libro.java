package pe.edu.idat.gestion.ms.ms_biblioteca.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "LIBRO", schema = "bd_biblioteca")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_libro")
    @SequenceGenerator(name = "seq_libro", sequenceName = "seq_libro", allocationSize = 1 )
    @Column(name = "IDLIBRO")
    private Long idLibro;

    @Column(name = "TITULO", nullable = false, length = 100)    //unique = solo se utilizaria si son valores unicos
    private String titulo;

    @Column(name = "AUTOR", nullable = false, length = 100)
    private String autor;

    @Column(name = "STOCK", nullable = false)
    private BigDecimal stock;

    @Column(name = "ESTADO")
    private Integer estado;

    @Column(name = "FECHA_CREACION")
    private LocalDate fechaCreacion;

}
