package com.inventario.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inventario.dto.InventarioRequest;
import com.inventario.model.Inventario;
import com.inventario.service.InventarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

@WebMvcTest(InventarioController.class)
public class InventarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InventarioService inventarioService;

    @Autowired
    private ObjectMapper objectMapper;

    private Inventario inventario;
    private InventarioRequest request;

    @BeforeEach
    void setUp() {
        inventario = new Inventario();
        inventario.setId(1L);
        inventario.setIdProducto(100L);
        inventario.setStockDisponible(50);

        request = new InventarioRequest();
        request.setIdProducto(100L);
        request.setStockDisponible(50);
    }

    @Test
    public void Listar_CuandoExisteInventario_RetornaListaYStatus200() throws Exception {
        when(inventarioService.listarInventarios()).thenReturn(List.of(inventario));

        mockMvc.perform(get("/api/v1/inventario"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].idProducto").value(100L))
                .andExpect(jsonPath("$[0].stockDisponible").value(50));

        verify(inventarioService, times(1)).listarInventarios();
    }

    @Test
    public void Listar_CuandoNoHayInventario_RetornaStatus204() throws Exception {
        when(inventarioService.listarInventarios()).thenReturn(new ArrayList<>());

        mockMvc.perform(get("/api/v1/inventario"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void BuscarPorIdProducto_RetornaInventarioYStatus200() throws Exception {
        when(inventarioService.buscarPorIdProducto(100L)).thenReturn(inventario);

        mockMvc.perform(get("/api/v1/inventario/productos/{idProducto}", 100L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stockDisponible").value(50));
    }

    @Test
    public void Guardar_ConDatosValidos_RetornaStatus201() throws Exception {
        when(inventarioService.crearInventario(any(InventarioRequest.class))).thenReturn(inventario);

        mockMvc.perform(post("/api/v1/inventario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idProducto").value(100L));
    }

    @Test
    public void Guardar_ConStockNegativo_RetornaStatus400() throws Exception {
        InventarioRequest invalido = new InventarioRequest();
        invalido.setIdProducto(100L);
        invalido.setStockDisponible(-5);

        mockMvc.perform(post("/api/v1/inventario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalido)))
                .andExpect(status().isBadRequest());

        verify(inventarioService, never()).crearInventario(any());
    }

    @Test
    public void Actualizar_ConDatosValidos_RetornaStatus200() throws Exception {
        when(inventarioService.actualizarInventario(eq(100L), any(InventarioRequest.class))).thenReturn(inventario);

        mockMvc.perform(put("/api/v1/inventario/productos/{idProducto}", 100L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());
    }

    @Test
    public void ModificarStock_RetornaInventarioActualizadoYStatus200() throws Exception {
        when(inventarioService.modificarStock(100L, -5)).thenReturn(inventario);

        mockMvc.perform(put("/api/v1/inventario/productos/{idProducto}/modificar", 100L)
                        .param("cantidad", "-5"))
                .andExpect(status().isOk());

        verify(inventarioService, times(1)).modificarStock(100L, -5);
    }

    @Test
    public void EliminarStock_RetornaStatus204() throws Exception {
        doNothing().when(inventarioService).eliminarInventario(100L);

        mockMvc.perform(delete("/api/v1/inventario/productos/{idProducto}", 100L))
                .andExpect(status().isNoContent());
    }
}