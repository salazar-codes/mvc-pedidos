package com.techingnotes.pedidos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

/**
 * MODELO: los datos del pedido.
 * Ojo: es una @Entity de JPA. Aquí se ve el "contra" de MVC:
 * tu dato del negocio está pegado a la base de datos.
 */
@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String producto;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal total;

    protected Pedido() {
        // requerido por JPA
    }

    public Pedido(String producto, int cantidad, BigDecimal precioUnitario, BigDecimal total) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
    }

    public Long getId() { return id; }
    public String getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
    public BigDecimal getTotal() { return total; }
}
