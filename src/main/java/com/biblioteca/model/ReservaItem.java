package com.biblioteca.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "reserva_items")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ReservaItem {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
 @ManyToOne(optional = false) @JoinColumn(name="id_reserva") private Reserva reserva;
 @ManyToOne(optional = false) @JoinColumn(name="id_ejemplar") private Ejemplar ejemplar;
}