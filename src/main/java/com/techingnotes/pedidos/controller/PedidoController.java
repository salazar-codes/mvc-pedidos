package com.techingnotes.pedidos.controller;

import com.techingnotes.pedidos.dto.PedidoRequest;
import com.techingnotes.pedidos.dto.PedidoResponse;
import com.techingnotes.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLADOR flaco: recibe, delega y responde. Cero reglas del negocio aquí.
 */
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PedidoResponse crear(@Valid @RequestBody PedidoRequest req) {
        return pedidoService.crear(req);
    }

    @GetMapping
    public List<PedidoResponse> listar() {
        return pedidoService.listar();
    }
}
