package com.biblioteca.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "libros")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Libro {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
 @Column(nullable = false) private String titulo;
 @Column(nullable = false) private String autor;
 @Column(nullable = false) private String categoria;
}