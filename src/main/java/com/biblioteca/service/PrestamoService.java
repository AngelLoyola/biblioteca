package com.biblioteca.service;
import com.biblioteca.model.*; import com.biblioteca.repository.*; import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.time.LocalDateTime;
@Service @RequiredArgsConstructor
public class PrestamoService {
 private final ReservaRepository reservaRepo; private final PrestamoRepository prestamoRepo; private final EjemplarRepository ejemplarRepo;
 @Transactional public void convertirReservaEnPrestamos(Integer idReserva){
   Reserva r = reservaRepo.findById(idReserva).orElseThrow(() -> new IllegalArgumentException("Reserva no existe"));
   if (r.getEstado()!=EstadoReserva.ACTIVA || r.getVenceEn().isBefore(LocalDateTime.now())) throw new IllegalStateException("La reserva no está activa o está vencida");
   Usuario socio = r.getSocio();
   int activos = prestamoRepo.countBySocioIdAndEstado(socio.getId(), EstadoPrestamo.ACTIVO);
   if (activos>=3) throw new IllegalStateException("El socio ya tiene 3 préstamos activos");
   for(ReservaItem item: r.getItems()){ if (activos>=3) break; Ejemplar ej = item.getEjemplar();
     prestamoRepo.save(Prestamo.builder().reserva(r).ejemplar(ej).socio(socio).fechaInicio(LocalDateTime.now()).fechaFin(LocalDateTime.now().plusDays(10)).estado(EstadoPrestamo.ACTIVO).build());
     ej.setEstado(EstadoEjemplar.PRESTADO); ejemplarRepo.save(ej); activos++; }
   r.setEstado(EstadoReserva.CONVERTIDA); reservaRepo.save(r);
 }
 @Transactional public void devolver(Integer idPrestamo, Integer idEjemplar){
   Prestamo p = prestamoRepo.findById(idPrestamo).orElseThrow(() -> new IllegalArgumentException("Préstamo no existe"));
   p.setEstado(EstadoPrestamo.DEVUELTO); prestamoRepo.save(p);
   Ejemplar e = ejemplarRepo.findById(idEjemplar).orElseThrow(() -> new IllegalArgumentException("Ejemplar no existe"));
   e.setEstado(EstadoEjemplar.DISPONIBLE); ejemplarRepo.save(e);
 }}