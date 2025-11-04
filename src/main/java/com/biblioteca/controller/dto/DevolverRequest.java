package com.biblioteca.controller.dto;
import jakarta.validation.constraints.NotNull;
public record DevolverRequest(@NotNull Integer idPrestamo, @NotNull Integer idEjemplar) {}