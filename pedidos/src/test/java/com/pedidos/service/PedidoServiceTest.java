package com.pedidos.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import com.pedidos.dto.PedidoRequest;
import com.pedidos.model.Pedido;
import com.pedidos.repository.PedidoRepository;
import com.pedidos.webclient.InventarioClient;
import com.pedidos.webclient.ProductoClient;
import com.pedidos.webclient.UsuarioClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class PedidoServiceTest {

    @InjectMocks
    private PedidoService pedidoService;

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @Mock
    private ProductoClient productoClient;

    @Mock
    private InventarioClient inventarioClient;

    private Pedido pedido;
    private PedidoRequest request;

    @BeforeEach
    void setUp() {
        pedido = new Pedido();
        pedido.setId(1L);
        pedido.setUsuarioId(10L);
        pedido.setProductoId(100L);
        pedido.setNombreProducto("PC Gamer");
        pedido.setCantidad(2);

        request = new PedidoRequest();
        request.setUsuarioId(10L);
        request.setProductoId(100L);
        request.setCantidad(2);
    }

    @Test
    public void ListarPedidos() {
        when(pedidoRepository.findAll()).thenReturn(List.of(pedido));
        List<Pedido> resultado = pedidoService.listarPedidos();
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("PC Gamer", resultado.get(0).getNombreProducto());
        verify(pedidoRepository, times(1)).findAll();
    }

    @Test
    public void BuscarPorId_CuandoExiste() {
        Long id = 1L;
        when(pedidoRepository.findById(id)).thenReturn(Optional.of(pedido));
        Pedido found = pedidoService.buscarPorId(id);
        assertNotNull(found);
        assertEquals(id, found.getId());
        assertEquals(10L, found.getUsuarioId());
        verify(pedidoRepository, times(1)).findById(id);
    }

    @Test
    public void BuscarPorId_CuandoNoExiste_LanzaException() {
        Long id = 9L;
        when(pedidoRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> {
            pedidoService.buscarPorId(id);
        });
        verify(pedidoRepository, times(1)).findById(id);
    }

    @Test
    public void GuardarPedido() {
        when(usuarioClient.obtenerUsuarioId(10L)).thenReturn(Map.of("id", 10L, "nombre", "Juan"));
        when(productoClient.obtenerProductoId(100L)).thenReturn(Map.of("id", 100L, "nombre", "PC Gamer"));
        when(inventarioClient.modificarStock(100L, -2)).thenReturn(Map.of("stockDisponible", 8));
        when(pedidoRepository.save(any(Pedido.class))).thenReturn(pedido);

        Pedido saved = pedidoService.guardarPedido(request);

        assertNotNull(saved);
        assertEquals(1L, saved.getId());
        assertEquals(100L, saved.getProductoId());
        assertEquals(2, saved.getCantidad());
        verify(inventarioClient, times(1)).modificarStock(100L, -2);
        verify(pedidoRepository, times(1)).save(any(Pedido.class));
    }

    @Test
    public void GuardarPedido_CuandoUsuarioNoExiste_LanzaException() {
        when(usuarioClient.obtenerUsuarioId(10L)).thenReturn(null);
        assertThrows(RuntimeException.class, () -> pedidoService.guardarPedido(request));
        verify(productoClient, never()).obtenerProductoId(anyLong());
        verify(inventarioClient, never()).modificarStock(anyLong(), anyInt());
    }

    @Test
    public void Eliminar_CuandoExiste() {
        Long id = 1L;
        when(pedidoRepository.findById(id)).thenReturn(Optional.of(pedido));
        doNothing().when(pedidoRepository).delete(any(Pedido.class));
        pedidoService.eliminar(id);
        verify(pedidoRepository, times(1)).findById(id);
        verify(pedidoRepository, times(1)).delete(any(Pedido.class));
    }
}