package com.biblioteca.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "ejemplares")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Ejemplar {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
 @ManyToOne(optional = false) @JoinColumn(name="id_libro") private Libro libro;
 @Column(unique = true, nullable = false) private String codigo;
 @Enumerated(EnumType.STRING) @Column(nullable = false) private EstadoEjemplar estado = EstadoEjemplar.DISPONIBLE;
}