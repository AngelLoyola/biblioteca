package com.biblioteca.repository;
import com.biblioteca.model.Libro; import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param; import java.util.List;
public interface LibroRepository extends JpaRepository<Libro, Integer>{
 @Query("SELECT l FROM Libro l WHERE lower(l.titulo) LIKE lower(concat('%',:q,'%')) OR lower(l.autor) LIKE lower(concat('%',:q,'%')) OR lower(l.categoria) LIKE lower(concat('%',:q,'%'))")
 List<Libro> buscar(@Param("q") String q);
}