package puntos.puntos.serviceTest;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import puntos.puntos.model.Puntos;
import puntos.puntos.repository.PuntosRepository;
import puntos.puntos.service.PuntosService;
import puntos.puntos.webclient.UsuarioClient;

import java.util.Date;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PuntosServiceTest {

    @InjectMocks
    private PuntosService puntosService;

    @Mock
    private PuntosRepository puntosRepository;

    @Mock
    private UsuarioClient usuarioClient;

    @Test
    public void testPuntosActuales_UsuarioExiste() {
        Long idUsuario = 1L;
        Puntos puntosMock = new Puntos(idUsuario, 150L, new Date());

        when(puntosRepository.findById(idUsuario)).thenReturn(Optional.of(puntosMock));

        Long puntosActuales = puntosService.puntosActuales(idUsuario);

        assertEquals(150L, puntosActuales);
    }

    @Test
    public void testPuntosActuales_UsuarioNoExiste() {
        Long idUsuario = 2L;

        when(puntosRepository.findById(idUsuario)).thenReturn(Optional.empty());

        Long puntosActuales = puntosService.puntosActuales(idUsuario);

        assertEquals(0L, puntosActuales);
    }

    @Test
    public void testAcumularPorCompra_UsuarioExiste() {
        Long idUsuario = 1L;
        Long puntosNuevos = 50L;
        Puntos puntosExistentes = new Puntos(idUsuario, 100L, new Date());

        when(usuarioClient.obtenerUsuarioId(idUsuario)).thenReturn(Map.of("id", idUsuario));
        when(puntosRepository.findByIdUsuario(idUsuario)).thenReturn(Optional.of(puntosExistentes));
        when(puntosRepository.save(any(Puntos.class))).thenReturn(puntosExistentes);

        puntosService.acumularPorCompra(idUsuario, puntosNuevos);

        assertEquals(150L, puntosExistentes.getCantidad());
        verify(puntosRepository, times(1)).save(puntosExistentes);
    }

    @Test
    public void testAcumularPorCompra_UsuarioNoExiste_LanzaExcepcion() {
        Long idUsuario = 99L;

        when(usuarioClient.obtenerUsuarioId(idUsuario)).thenReturn(null);

        assertThrows(RuntimeException.class, () -> puntosService.acumularPorCompra(idUsuario, 50L));
        verify(puntosRepository, never()).save(any(Puntos.class));
    }

    @Test
    public void testCanjearPuntos_Exitoso() {
        Long idUsuario = 1L;
        Long puntosACanjear = 30L;
        Puntos puntosExistentes = new Puntos(idUsuario, 100L, new Date());

        when(usuarioClient.obtenerUsuarioId(idUsuario)).thenReturn(Map.of("id", idUsuario));
        when(puntosRepository.findByIdUsuario(idUsuario)).thenReturn(Optional.of(puntosExistentes));
        when(puntosRepository.save(any(Puntos.class))).thenReturn(puntosExistentes);

        boolean resultado = puntosService.canjearPuntos(idUsuario, puntosACanjear);

        assertTrue(resultado);
        assertEquals(70L, puntosExistentes.getCantidad());
        verify(puntosRepository, times(1)).save(puntosExistentes);
    }

    @Test
    public void testCanjearPuntos_Insuficientes() {
        Long idUsuario = 1L;
        Long puntosACanjear = 200L;
        Puntos puntosExistentes = new Puntos(idUsuario, 100L, new Date());

        when(usuarioClient.obtenerUsuarioId(idUsuario)).thenReturn(Map.of("id", idUsuario));
        when(puntosRepository.findByIdUsuario(idUsuario)).thenReturn(Optional.of(puntosExistentes));

        boolean resultado = puntosService.canjearPuntos(idUsuario, puntosACanjear);

        assertFalse(resultado);
        assertEquals(100L, puntosExistentes.getCantidad()); // Los puntos se mantienen intactos
        verify(puntosRepository, never()).save(any(Puntos.class));
    }
}
