package com.biblioteca.model;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name = "prestamos")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Prestamo {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
 @ManyToOne(optional = false) @JoinColumn(name="id_reserva") private Reserva reserva;
 @ManyToOne(optional = false) @JoinColumn(name="id_ejemplar") private Ejemplar ejemplar;
 @ManyToOne(optional = false) @JoinColumn(name="id_socio") private Usuario socio;
 private LocalDateTime fechaInicio; private LocalDateTime fechaFin;
 @Enumerated(EnumType.STRING) private EstadoPrestamo estado = EstadoPrestamo.ACTIVO;
}