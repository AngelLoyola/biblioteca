package com.biblioteca.controller;
import com.biblioteca.controller.dto.DevolverRequest; import com.biblioteca.service.PrestamoService; import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/prestamos") @RequiredArgsConstructor
public class PrestamoController {
  private final PrestamoService service;
  @PostMapping("/convertir/{idReserva}") public ResponseEntity<?> convertir(@PathVariable Integer idReserva){
    service.convertirReservaEnPrestamos(idReserva);
    return ResponseEntity.ok(Map.of("ok",true,"mensaje","Reserva convertida en préstamos (10 días)"));
  }
  @PostMapping("/devolver") public ResponseEntity<?> devolver(@Valid @RequestBody DevolverRequest req){
    service.devolver(req.idPrestamo(), req.idEjemplar());
    return ResponseEntity.ok(Map.of("ok",true,"mensaje","Devolución registrada y ejemplar disponible"));
  }
}