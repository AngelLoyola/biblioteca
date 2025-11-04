package com.biblioteca.repository;
import com.biblioteca.model.*; import org.springframework.data.jpa.repository.JpaRepository;
public interface PrestamoRepository extends JpaRepository<Prestamo, Integer>{
 int countBySocioIdAndEstado(Integer socioId, EstadoPrestamo estado);
}