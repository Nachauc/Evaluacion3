package Pagos.pagos.service;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import Pagos.pagos.dto.PagoRequest;
import Pagos.pagos.exception.PedidoNoEncontradoException;
import Pagos.pagos.model.Pago;
import Pagos.pagos.repository.PagoRepository;
import Pagos.pagos.webclient.PedidoClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class PagosServiceTest {

    @InjectMocks
    private PagoService pagoService;

    @Mock
    private PagoRepository pagoRepository;

    @Mock
    private PedidoClient pedidoClient;

    private Pago pago;
    private PagoRequest request;

    @BeforeEach
    void setUp() {
        pago = new Pago();
        pago.setId(1L);
        pago.setPedidoId(500L);
        pago.setMonto(25000.0);
        pago.setMetodoPago("credito");
        pago.setEstado("APROBADO");
        pago.setTransaccionExternaId("UwU Banco123");
        pago.setFechaPago(LocalDateTime.now());

        request = new PagoRequest();
        request.setPedidoId(500L);
        request.setMonto(25000.0);
        request.setMetodoPago("credito");
    }

    @Test
    public void ListarTodos() {
        when(pagoRepository.findAll()).thenReturn(List.of(pago));
        List<Pago> resultado = pagoService.listarTodos();
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("APROBADO", resultado.get(0).getEstado());
        verify(pagoRepository, times(1)).findAll();
    }

    @Test
    public void ObtenerPorId_CuandoExiste() {
        Long id = 1L;
        when(pagoRepository.findById(id)).thenReturn(Optional.of(pago));
        Pago found = pagoService.obtenerPorId(id);
        assertNotNull(found);
        assertEquals(id, found.getId());
        assertEquals(500L, found.getPedidoId());
        verify(pagoRepository, times(1)).findById(id);
    }

    @Test
    public void ObtenerPorId_CuandoNoExiste_RetornaNull() {
        Long id = 99L;
        when(pagoRepository.findById(id)).thenReturn(Optional.empty());
        Pago found = pagoService.obtenerPorId(id);
        assertNull(found);
        verify(pagoRepository, times(1)).findById(id);
    }

    @Test
    public void ProcesarPago_CuandoPedidoExiste() {
        when(pedidoClient.obtenerPedidoPorId(500L)).thenReturn(Map.of("id", 500L, "productoId", 10L));
        when(pagoRepository.save(any(Pago.class))).thenReturn(pago);

        Pago saved = pagoService.procesarPago(request);

        assertNotNull(saved);
        assertEquals(1L, saved.getId());
        assertEquals("credito", saved.getMetodoPago());
        assertEquals(25000.0, saved.getMonto());
        verify(pagoRepository, times(1)).save(any(Pago.class));
    }

    @Test
    public void ProcesarPago_CuandoPedidoNoExiste_LanzaExcepcion() {
        when(pedidoClient.obtenerPedidoPorId(500L)).thenReturn(null);

        assertThrows(PedidoNoEncontradoException.class, () -> pagoService.procesarPago(request));
        verify(pagoRepository, never()).save(any(Pago.class));
    }


}
