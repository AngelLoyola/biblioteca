package com.biblioteca.controller.dto;
import jakarta.validation.constraints.Min; import jakarta.validation.constraints.NotNull;
public record CrearReservaRequest(@NotNull Integer idSocio, @NotNull Integer idLibro, @Min(1) int cantidad) {}