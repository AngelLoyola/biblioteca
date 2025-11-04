package com.biblioteca.service;
import com.biblioteca.model.*; import com.biblioteca.repository.*; import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime; import java.util.List;
@Service @RequiredArgsConstructor
public class ReservaService {
 private final UsuarioRepository usuarioRepo; private final LibroRepository libroRepo;
 private final EjemplarRepository ejemplarRepo; private final ReservaRepository reservaRepo; private final ReservaItemRepository reservaItemRepo;
 @Transactional public Integer reservar(Integer idSocio, Integer idLibro, int cantidad){
   Usuario socio = usuarioRepo.findById(idSocio).orElseThrow(() -> new IllegalArgumentException("Socio no existe"));
   if (socio.getRol()!=Rol.SOCIO || socio.getEstadoSocio()!=EstadoSocio.VALIDADO) throw new IllegalStateException("Solo SOCIO VALIDADO puede reservar");
   libroRepo.findById(idLibro).orElseThrow(() -> new IllegalArgumentException("Libro no existe"));
   List<Ejemplar> disponibles = ejemplarRepo.findByLibroIdAndEstado(idLibro, EstadoEjemplar.DISPONIBLE);
   if (disponibles.size()<cantidad) throw new IllegalStateException("No hay suficientes ejemplares DISPONIBLE");
   Reserva r = Reserva.builder().socio(socio).fechaReserva(LocalDateTime.now()).venceEn(LocalDateTime.now().plusDays(3)).estado(EstadoReserva.ACTIVA).build();
   r = reservaRepo.save(r);
   for(int i=0;i<cantidad;i++){ Ejemplar ej = disponibles.get(i); reservaItemRepo.save(ReservaItem.builder().reserva(r).ejemplar(ej).build()); ej.setEstado(EstadoEjemplar.RESERVADO); ejemplarRepo.save(ej); }
   return r.getId();
 }}