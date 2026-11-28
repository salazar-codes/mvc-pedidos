package com.techingnotes.pedidos.dto;

import com.techingnotes.pedidos.model.Pedido;

import java.math.BigDecimal;

/** VISTA: en una API REST, la vista es este JSON que vuelve al cliente. */
public record PedidoResponse(Long id, String producto, int cantidad, BigDecimal total) {

    public static PedidoResponse de(Pedido pedido) {
        return new PedidoResponse(pedido.getId(), pedido.getProducto(), pedido.getCantidad(), pedido.getTotal());
    }
}
