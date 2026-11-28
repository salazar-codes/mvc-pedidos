package com.techingnotes.pedidos.service;

import com.techingnotes.pedidos.dto.PedidoRequest;
import com.techingnotes.pedidos.dto.PedidoResponse;
import com.techingnotes.pedidos.model.Pedido;
import com.techingnotes.pedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * MODELO (reglas del negocio): aquí vive la lógica, NO en el controller.
 * Regla de ejemplo: si pides 12 o más unidades, tienes 10% de descuento.
 */
@Service
public class PedidoService {

    static final int CANTIDAD_PARA_DESCUENTO = 12;
    static final BigDecimal DESCUENTO = new BigDecimal("0.10");

    private final PedidoRepository repository;

    public PedidoService(PedidoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public PedidoResponse crear(PedidoRequest request) {
        BigDecimal total = calcularTotal(request.cantidad(), request.precioUnitario());
        Pedido pedido = new Pedido(request.producto(), request.cantidad(), request.precioUnitario(), total);
        return PedidoResponse.de(repository.save(pedido));
    }

    @Transactional(readOnly = true)
    public List<PedidoResponse> listar() {
        return repository.findAll().stream().map(PedidoResponse::de).toList();
    }

    BigDecimal calcularTotal(int cantidad, BigDecimal precioUnitario) {
        BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(cantidad));
        if (cantidad >= CANTIDAD_PARA_DESCUENTO) {
            subtotal = subtotal.subtract(subtotal.multiply(DESCUENTO));
        }
        return subtotal.setScale(2, RoundingMode.HALF_UP);
    }
}
