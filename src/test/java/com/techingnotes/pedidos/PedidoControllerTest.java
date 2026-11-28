package com.techingnotes.pedidos;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Prueba el flujo completo: cliente → controller → service → repository → BD → JSON. */
@SpringBootTest
@AutoConfigureMockMvc
class PedidoControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void creaPedidoYDevuelveJson() throws Exception {
        mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"producto\":\"cafe\",\"cantidad\":12,\"precioUnitario\":2.50}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.producto").value("cafe"))
                .andExpect(jsonPath("$.total").value(27.00));
    }

    @Test
    void rechazaCantidadCero() throws Exception {
        mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON)
                        .content("{\"producto\":\"cafe\",\"cantidad\":0,\"precioUnitario\":2.50}"))
                .andExpect(status().isBadRequest());
    }
}
