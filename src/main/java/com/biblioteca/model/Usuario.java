package com.biblioteca.model;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name = "usuarios")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Usuario {
 @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
 private String nombre; private String apellido;
 @Column(unique = true, nullable = false) private String dni;
 @Column(unique = true, nullable = false) private String email;
 @Column(name="pass_hash", nullable = false) private String passHash;
 @Enumerated(EnumType.STRING) @Column(nullable = false) private Rol rol;
 @Enumerated(EnumType.STRING) @Column(name="estado_socio") private EstadoSocio estadoSocio = EstadoSocio.PENDIENTE;
}