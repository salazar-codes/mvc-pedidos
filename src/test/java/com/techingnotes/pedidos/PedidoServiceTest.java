package com.techingnotes.pedidos.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class PedidoServiceTest {

    private final PedidoService service = new PedidoService(null);

    @Test
    void sinDescuentoConMenosDe12() {
        assertThat(service.calcularTotal(3, new BigDecimal("2.50"))).isEqualByComparingTo("7.50");
    }

    @Test
    void conDescuentoDel10PorCientoDesde12() {
        assertThat(service.calcularTotal(12, new BigDecimal("2.50"))).isEqualByComparingTo("27.00");
    }
}
