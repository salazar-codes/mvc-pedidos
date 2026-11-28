package com.techingnotes.pedidos.repository;

import com.techingnotes.pedidos.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

/** MODELO (acceso a datos): habla con la base de datos. */
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
