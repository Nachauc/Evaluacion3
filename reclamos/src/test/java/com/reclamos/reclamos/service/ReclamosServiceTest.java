package com.reclamos.reclamos.service;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.reclamos.reclamos.dto.ReclamoRequest;
import com.reclamos.reclamos.model.Reclamos;
import com.reclamos.reclamos.repository.ReclamosRepository;
import com.reclamos.reclamos.webclient.PedidoClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class ReclamosServiceTest {

    @InjectMocks
    private ReclamoService reclamoService;

    @Mock
    private ReclamosRepository reclamosRepository;

    @Mock
    private PedidoClient pedidoClient;

    private Reclamos reclamos;
    private ReclamoRequest request;

    @BeforeEach
    void setUp() {
        reclamos = new Reclamos();
        reclamos.setId(1L);
        reclamos.setNombreUsuario("Camila");
        reclamos.setDescripcionReclamo("El producto llego roto.");
        reclamos.setPedidoId(500L);
        reclamos.setFechaReclamo(new Date());

        request = new ReclamoRequest();
        request.setNombreUsuario("Camila");
        request.setDescripcionReclamo("El producto llego roto.");
        request.setPedidoId(500L);
    }

    @Test
    public void ListarReclamos() {
        when(reclamosRepository.findAll()).thenReturn(List.of(reclamos));

        List<Reclamos> resultado = reclamoService.listarReclamos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("El producto llego roto.", resultado.get(0).getDescripcionReclamo());
        verify(reclamosRepository, times(1)).findAll();
    }

    @Test
    public void BuscarReclamoPorId_CuandoExiste() {
        Long id = 1L;
        when(reclamosRepository.findById(id)).thenReturn(Optional.of(reclamos));
        Reclamos found = reclamoService.buscarReclamoPorId(id);
        assertNotNull(found);
        assertEquals(id, found.getId());
        verify(reclamosRepository, times(1)).findById(id);
    }
    @Test
    public void BuscarReclamoPorId_CuandoNoExiste_LanzaRuntimeException() {
        Long id = 99L;
        when(reclamosRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> {
            reclamoService.buscarReclamoPorId(id);
        });
    }

    @Test
    public void AgregarReclamo_CuandoPedidoExiste() {
        when(pedidoClient.obtenerPedidoPorId(500L)).thenReturn(Map.of("id", 500L));
        when(reclamosRepository.save(any(Reclamos.class))).thenReturn(reclamos);

        Reclamos saved = reclamoService.agregarReclamo(request);

        assertNotNull(saved);
        assertEquals("Camila", saved.getNombreUsuario());
        assertEquals("El producto llego roto.", saved.getDescripcionReclamo());
        assertEquals(500L, saved.getPedidoId());
        verify(reclamosRepository, times(1)).save(any(Reclamos.class));
    }

    @Test
    public void AgregarReclamo_CuandoPedidoNoExiste_LanzaExcepcion() {
        when(pedidoClient.obtenerPedidoPorId(500L)).thenReturn(null);

        assertThrows(RuntimeException.class, () -> reclamoService.agregarReclamo(request));
        verify(reclamosRepository, never()).save(any(Reclamos.class));
    }


    @Test
    public void ActualizarReclamo_CuandoExiste() {
        Long id = 1L;
        when(reclamosRepository.findById(id)).thenReturn(Optional.of(reclamos));
        when(reclamosRepository.save(any(Reclamos.class))).thenReturn(reclamos);
        Reclamos actual = reclamoService.actualizarReclamo(id, request);
        assertNotNull(actual);
        verify(reclamosRepository, times(1)).findById(id);
        verify(reclamosRepository, times(1)).save(any(Reclamos.class));
    }

    @Test
    public void EliminarReclamo_CuandoExiste() {
        Long id = 1L;
        when(reclamosRepository.findById(id)).thenReturn(Optional.of(reclamos));
        doNothing().when(reclamosRepository).delete(any(Reclamos.class));
        reclamoService.eliminarReclamo(id);
        verify(reclamosRepository, times(1)).findById(id);
        verify(reclamosRepository, times(1)).delete(any(Reclamos.class));
    }

}
