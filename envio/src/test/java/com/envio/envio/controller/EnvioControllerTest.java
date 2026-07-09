package com.envio.envio.controller;

import com.envio.envio.dto.EnvioRequest;
import com.envio.envio.model.Envio;
import com.envio.envio.service.EnvioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Date;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EnvioController.class)
public class EnvioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EnvioService envioService;

    @Autowired
    private ObjectMapper objectMapper;

    private Envio envio;
    private EnvioRequest envioRequest;

    @BeforeEach
    void setUp() {
        // Inicializamos los objetos que usaremos en las pruebas
        envio = new Envio(1L, 100L, 200L, new Date(), "Avenida Siempre Viva 742", "En camino");

        envioRequest = new EnvioRequest();
        envioRequest.setIdPedido(100L);
        envioRequest.setIdUsuario(200L);
        envioRequest.setDireccion("Avenida Siempre Viva 742");
        envioRequest.setEstado("En camino");
    }

    @Test
    void testListar() throws Exception {
        var envios = List.of(envio);
        when(envioService.listar()).thenReturn(envios);

        mockMvc.perform(get("/api/v1/envios")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].direccion").value("Avenida Siempre Viva 742"));
    }

    @Test
    void testCrear() throws Exception {
        when(envioService.guardar(any(EnvioRequest.class))).thenReturn(envio);

        mockMvc.perform(post("/api/v1/envios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(envioRequest)))
                .andExpect(status().isOk()) // Tu controlador devuelve 200 OK
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.estado").value("En camino"));
    }

    @Test
    void testBuscar() throws Exception {
        when(envioService.buscarPorId(1L)).thenReturn(envio);

        mockMvc.perform(get("/api/v1/envios/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.idPedido").value(100L));
    }

    @Test
    void testActualizar() throws Exception {
        when(envioService.actualizar(eq(1L), any(EnvioRequest.class))).thenReturn(envio);

        mockMvc.perform(put("/api/v1/envios/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(envioRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.direccion").value("Avenida Siempre Viva 742"));
    }

    @Test
    void testEliminar() throws Exception {
        doNothing().when(envioService).eliminar(1L);

        mockMvc.perform(delete("/api/v1/envios/{id}", 1L))
                .andExpect(status().isNoContent()); // Tu controlador devuelve ResponseEntity.noContent() [cite: 74]
    }
}