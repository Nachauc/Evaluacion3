package com.pedidos.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pedidos.dto.PedidoRequest;
import com.pedidos.model.Pedido;
import com.pedidos.service.PedidoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@WebMvcTest(PedidoController.class)
public class PedidoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PedidoService pedidoService;

    @Autowired
    private ObjectMapper objectMapper;

    private Pedido pedido;
    private PedidoRequest request;

    @BeforeEach
    void setUp() {
        pedido = new Pedido();
        pedido.setId(1L);
        pedido.setUsuarioId(10L);
        pedido.setProductoId(100L);
        pedido.setNombreProducto("PC Gamer");

        request = new PedidoRequest();
        request.setUsuarioId(10L);
        request.setProductoId(100L);
        request.setCantidad(2);
    }

    @Test
    public void Listar_CuandoHayPedidos_RetornaListaYStatus200() throws Exception {
        when(pedidoService.listarPedidos()).thenReturn(List.of(pedido));
        mockMvc.perform(get("/api/v1/pedidos"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].nombreProducto").value("PC Gamer"))
                .andExpect(jsonPath("$[0].usuarioId").value(10L));

        verify(pedidoService, times(1)).listarPedidos();
    }

    @Test
    public void Listar_CuandoNoHayPedidos_RetornaStatus204() throws Exception {
        when(pedidoService.listarPedidos()).thenReturn(new ArrayList<>());
        mockMvc.perform(get("/api/v1/pedidos"))
                .andExpect(status().isNoContent());

        verify(pedidoService, times(1)).listarPedidos();
    }

    @Test
    public void BuscarPorId_CuandoExiste_RetornaPedidoYStatus200() throws Exception {
        Long id = 1L;
        when(pedidoService.buscarPorId(id)).thenReturn(pedido);

        mockMvc.perform(get("/api/v1/pedidos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombreProducto").value("PC Gamer"));

        verify(pedidoService, times(1)).buscarPorId(id);
    }
    @Test
    public void Crear_ConDatosValidos_RetornaPedidoYStatus201() throws Exception {
        when(pedidoService.guardarPedido(any(PedidoRequest.class))).thenReturn(pedido);
        mockMvc.perform(post("/api/v1/pedidos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.productoId").value(100L));

        verify(pedidoService, times(1)).guardarPedido(any(PedidoRequest.class));
    }
    @Test
    public void Eliminar_RetornaStatus204() throws Exception {
        Long id = 1L;
        doNothing().when(pedidoService).eliminar(id);
        mockMvc.perform(delete("/api/v1/pedidos/{id}", id))
                .andExpect(status().isNoContent());
        verify(pedidoService, times(1)).eliminar(id);
    }



}
