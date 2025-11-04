package com.biblioteca.repository;
import com.biblioteca.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface EjemplarRepository extends JpaRepository<Ejemplar, Integer>{
 List<Ejemplar> findByLibroIdAndEstado(Integer libroId, EstadoEjemplar estado);
}