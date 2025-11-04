package com.biblioteca.model;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime; import java.util.*;
@Entity @Table(name = "reservas")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Reserva {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
 @ManyToOne(optional = false) @JoinColumn(name="id_socio") private Usuario socio;
 private LocalDateTime fechaReserva; private LocalDateTime venceEn;
 @Enumerated(EnumType.STRING) private EstadoReserva estado = EstadoReserva.ACTIVA;
 @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL, orphanRemoval = true)
 @Builder.Default private List<ReservaItem> items = new ArrayList<>();
}