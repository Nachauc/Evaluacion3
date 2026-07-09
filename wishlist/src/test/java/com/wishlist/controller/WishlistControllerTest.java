package com.wishlist.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wishlist.model.Wishlist;
import com.wishlist.service.WishlistService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WishlistController.class)
public class WishlistControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WishlistService wishlistService;

    @Autowired
    private ObjectMapper objectMapper;

    private Wishlist wishlistMock;

    @BeforeEach
    void setUp() {
        wishlistMock = new Wishlist();
        wishlistMock.setId(1L);
        wishlistMock.setUsuarioId(10L);
        wishlistMock.setProductoId(100L);
        wishlistMock.setNombreProducto("Teclado Mecánico");
    }

    @Test
    public void crearWishlist_CuandoUsuarioEsValido_RetornaMensajeY201() throws Exception {
        Long usuarioId = 10L;
        doNothing().when(wishlistService).crearWishlist(usuarioId);

        mockMvc.perform(post("/api/v1/wishlists/usuario/{usuarioId}", usuarioId))
                .andExpect(status().isCreated())
                .andExpect(content().string(containsString("Wishlist inicializada con éxito para el usuario " + usuarioId)));

        verify(wishlistService, times(1)).crearWishlist(usuarioId);
    }

    @Test
    public void eliminarWishlist_CuandoUsuarioExiste_RetornaMensajeY200() throws Exception {
        Long usuarioId = 10L;
        doNothing().when(wishlistService).eliminarWishlist(usuarioId);

        mockMvc.perform(delete("/api/v1/wishlists/usuario/{usuarioId}", usuarioId))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Wishlist eliminada por completo para el usuario " + usuarioId)));

        verify(wishlistService, times(1)).eliminarWishlist(usuarioId);
    }

    @Test
    public void agregarProducto_ConDatosValidos_RetornaWishlistGuardadaY201() throws Exception {
        Long usuarioId = 10L;
        Long productoId = 100L;
        when(wishlistService.agregarProducto(usuarioId, productoId)).thenReturn(wishlistMock);

        mockMvc.perform(post("/api/v1/wishlists/usuario/{usuarioId}/producto/{productoId}", usuarioId, productoId))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.usuarioId").value(10))
                .andExpect(jsonPath("$.productoId").value(100))
                .andExpect(jsonPath("$.nombreProducto").value("Teclado Mecánico"));

        verify(wishlistService, times(1)).agregarProducto(usuarioId, productoId);
    }

    @Test
    public void eliminarProductoDeWishlist_CuandoExiste_RetornaMensajeY200() throws Exception {
        Long usuarioId = 10L;
        Long productoId = 100L;
        doNothing().when(wishlistService).eliminarProductoDeWishlist(usuarioId, productoId);

        mockMvc.perform(delete("/api/v1/wishlists/usuario/{usuarioId}/producto/{productoId}", usuarioId, productoId))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Producto quitado de la wishlist con éxito")));

        verify(wishlistService, times(1)).eliminarProductoDeWishlist(usuarioId, productoId);
    }

    @Test
    public void pasarWishlistAPedido_ConItems_RetornaListaY200() throws Exception {
        Long usuarioId = 10L;
        List<Wishlist> listaDePrueba = List.of(wishlistMock);
        when(wishlistService.pasarWishlistAPedido(usuarioId)).thenReturn(listaDePrueba);

        mockMvc.perform(post("/api/v1/wishlists/usuario/{usuarioId}/pasar-a-pedido", usuarioId))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombreProducto").value("Teclado Mecánico"));

        verify(wishlistService, times(1)).pasarWishlistAPedido(usuarioId);
    }
}