package com.biblioteca.controller;
import com.biblioteca.model.Libro; import com.biblioteca.repository.LibroRepository; import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/libros") @RequiredArgsConstructor
public class LibroController {
  private final LibroRepository repo;
  @GetMapping public List<Libro> buscar(@RequestParam(name="buscar", required=false, defaultValue="") String q){
    if(q==null || q.isBlank()) return repo.findAll(); return repo.buscar(q);
  }
}