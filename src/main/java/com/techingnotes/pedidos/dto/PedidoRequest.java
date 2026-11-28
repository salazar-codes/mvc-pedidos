package com.techingnotes.pedidos.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/** Lo que manda el CLIENTE en la petición. */
public record PedidoRequest(
        @NotBlank String producto,
        @Min(1) int cantidad,
        @NotNull @Positive BigDecimal precioUnitario) {
}
