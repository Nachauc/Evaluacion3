package com.wishlist.service;

import com.wishlist.model.Wishlist;
import com.wishlist.repository.WishlistRepository;
import com.wishlist.webclient.ProductoClient;
import com.wishlist.webclient.UsuarioClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class WishlistServiceTest {

    @Mock
    private WishlistRepository wishlistRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @Mock
    private ProductoClient productoClient;

    @InjectMocks
    private WishlistService wishlistService;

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
    public void crearWishlist_CuandoUsuarioExiste_NoLanzaExcepcion() {
        Long usuarioId = 10L;
        when(usuarioClient.obtenerUsuarioId(usuarioId)).thenReturn(Map.of("id", usuarioId, "nombre", "Usuario Falso"));

        assertDoesNotThrow(() -> wishlistService.crearWishlist(usuarioId));

        verify(usuarioClient, times(1)).obtenerUsuarioId(usuarioId);
    }

    @Test
    public void crearWishlist_CuandoUsuarioNoExiste_LanzaRuntimeException() {
        Long usuarioId = 99L;
        when(usuarioClient.obtenerUsuarioId(usuarioId)).thenReturn(Collections.emptyMap());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            wishlistService.crearWishlist(usuarioId);
        });

        assertEquals("Usuario no encontrado, acción no permitida", exception.getMessage());
        verify(usuarioClient, times(1)).obtenerUsuarioId(usuarioId);
    }

    @Test
    public void eliminarWishlist_LlamadaCorrectaAlRepositorio() {
        Long usuarioId = 10L;
        doNothing().when(wishlistRepository).deleteByUsuarioId(usuarioId);

        wishlistService.eliminarWishlist(usuarioId);

        verify(wishlistRepository, times(1)).deleteByUsuarioId(usuarioId);
    }

    @Test
    public void agregarProducto_ConDatosValidos_RetornaProductoGuardado() {
        Long usuarioId = 10L;
        Long productoId = 100L;

        when(usuarioClient.obtenerUsuarioId(usuarioId)).thenReturn(Map.of("id", usuarioId));
        when(productoClient.obtenerProductoId(productoId)).thenReturn(Map.of("id", productoId, "nombre", "Teclado Mecánico"));
        when(wishlistRepository.existsByUsuarioIdAndProductoId(usuarioId, productoId)).thenReturn(false);
        when(wishlistRepository.save(any(Wishlist.class))).thenReturn(wishlistMock);

        Wishlist resultado = wishlistService.agregarProducto(usuarioId, productoId);

        assertNotNull(resultado);
        assertEquals("Teclado Mecánico", resultado.getNombreProducto());
        assertEquals(usuarioId, resultado.getUsuarioId());
        assertEquals(productoId, resultado.getProductoId());

        verify(wishlistRepository, times(1)).save(any(Wishlist.class));
    }

    @Test
    public void agregarProducto_CuandoYaExisteEnWishlist_LanzaRuntimeException() {
        Long usuarioId = 10L;
        Long productoId = 100L;

        when(usuarioClient.obtenerUsuarioId(usuarioId)).thenReturn(Map.of("id", usuarioId));
        when(productoClient.obtenerProductoId(productoId)).thenReturn(Map.of("id", productoId, "nombre", "Teclado Mecánico"));
        when(wishlistRepository.existsByUsuarioIdAndProductoId(usuarioId, productoId)).thenReturn(true);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            wishlistService.agregarProducto(usuarioId, productoId);
        });

        assertEquals("El producto ya se encuentra en la wishlist", exception.getMessage());
        verify(wishlistRepository, never()).save(any(Wishlist.class));
    }

    @Test
    public void eliminarProductoDeWishlist_LlamadaCorrectaAlRepositorio() {
        Long usuarioId = 10L;
        Long productoId = 100L;
        doNothing().when(wishlistRepository).deleteByUsuarioIdAndProductoId(usuarioId, productoId);

        wishlistService.eliminarProductoDeWishlist(usuarioId, productoId);

        verify(wishlistRepository, times(1)).deleteByUsuarioIdAndProductoId(usuarioId, productoId);
    }

    @Test
    public void pasarWishlistAPedido_CuandoTieneItems_RetornaListaYVaciaBaseDatos() {
        Long usuarioId = 10L;
        List<Wishlist> wishlistMockList = List.of(wishlistMock);

        when(wishlistRepository.findByUsuarioId(usuarioId)).thenReturn(wishlistMockList);
        doNothing().when(wishlistRepository).deleteByUsuarioId(usuarioId);

        List<Wishlist> resultadoList = wishlistService.pasarWishlistAPedido(usuarioId);

        assertNotNull(resultadoList);
        assertEquals(1, resultadoList.size());
        assertEquals("Teclado Mecánico", resultadoList.get(0).getNombreProducto());

        verify(wishlistRepository, times(1)).deleteByUsuarioId(usuarioId);
    }

    @Test
    public void pasarWishlistAPedido_CuandoWishlistEstaVacia_LanzaRuntimeException() {
        Long usuarioId = 10L;

        when(wishlistRepository.findByUsuarioId(usuarioId)).thenReturn(Collections.emptyList());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            wishlistService.pasarWishlistAPedido(usuarioId);
        });

        assertEquals("La wishlist está vacía, no hay productos para procesar", exception.getMessage());
        verify(wishlistRepository, never()).deleteByUsuarioId(anyLong());
    }
}