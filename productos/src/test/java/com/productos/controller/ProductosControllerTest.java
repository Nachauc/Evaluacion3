package com.productos.controller;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.productos.dto.ProductoRequest;
import com.productos.model.Producto;
import com.productos.service.ProductoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;


@WebMvcTest(ProductoController.class)
public class ProductosControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductoService productoService;

    @Autowired
    private ObjectMapper objectMapper;

    private Producto producto;
    private ProductoRequest request;

    @BeforeEach
    void setUp() {
        producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Teclado Mecanico");
        producto.setPrecio(45000);
        producto.setDescripcion("Teclado RGB gamer ");
        producto.setCategoria("Perifericos");

        request = new ProductoRequest();
        request.setNombre("Teclado Mecanico");
        request.setPrecio(45000);
        request.setDescripcion("Teclado RGB gamer");
        request.setCategoria("Perifericos");
    }

    @Test
    public void Listar_CuandoExistenProductos_RetornaListaYStatus200() throws Exception {
        when(productoService.listarTodos()).thenReturn(List.of(producto));

        mockMvc.perform(get("/api/v1/productos"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].nombre").value("Teclado Mecanico"))
                .andExpect(jsonPath("$[0].precio").value(45000));

        verify(productoService, times(1)).listarTodos();
    }

    @Test
    public void Listar_CuandoNoExistenProductos_RetornaStatus204() throws Exception {
        when(productoService.listarTodos()).thenReturn(new ArrayList<>());
        mockMvc.perform(get("/api/v1/productos"))
                .andExpect(status().isNoContent());

        verify(productoService, times(1)).listarTodos();
    }

    @Test
    public void BuscarPorId_CuandoExiste_RetornaProductoYStatus200() throws Exception {
        Long id = 1L;
        when(productoService.buscarPorId(id)).thenReturn(producto);
        mockMvc.perform(get("/api/v1/productos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombre").value("Teclado Mecanico"));

        verify(productoService, times(1)).buscarPorId(id);
    }

    @Test
    public void Guardar_ConDatosValidos_RetornaProductoYStatus201() throws Exception {
        when(productoService.crearDesdeRequest(any(ProductoRequest.class))).thenReturn(producto);

        mockMvc.perform(post("/api/v1/productos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.categoria").value("Perifericos"));

        verify(productoService, times(1)).crearDesdeRequest(any(ProductoRequest.class));
    }

    @Test
    public void Actualizar_ConDatosValidos_RetornaProductoYStatus200() throws Exception {
        Long id = 1L;
        when(productoService.actualizar(eq(id), any(ProductoRequest.class))).thenReturn(producto);

        mockMvc.perform(put("/api/v1/productos/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));

        verify(productoService, times(1)).actualizar(eq(id), any(ProductoRequest.class));
    }

    @Test
    public void Eliminar_RetornaStatus204() throws Exception {
        Long id = 1L;
        doNothing().when(productoService).eliminar(id);

        mockMvc.perform(delete("/api/v1/productos/{id}", id))
                .andExpect(status().isNoContent());

        verify(productoService, times(1)).eliminar(id);
    }

}
