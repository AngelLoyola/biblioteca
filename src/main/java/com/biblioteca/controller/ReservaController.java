package com.biblioteca.controller;
import com.biblioteca.controller.dto.CrearReservaRequest; import com.biblioteca.service.ReservaService; import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/reservas") @RequiredArgsConstructor
public class ReservaController {
  private final ReservaService service;
  @PostMapping public ResponseEntity<?> crear(@Valid @RequestBody CrearReservaRequest req){
    Integer id = service.reservar(req.idSocio(), req.idLibro(), req.cantidad());
    return ResponseEntity.ok(Map.of("idReserva", id, "mensaje","Reserva creada (vence en 3 días)"));
  }
}