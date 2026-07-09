package com.envio.envio.service;

import com.envio.envio.dto.EnvioRequest;
import com.envio.envio.exception.EnvioNoEncontradoException;
import com.envio.envio.model.Envio;
import com.envio.envio.repository.EnvioRepository;
import com.envio.envio.webClient.PedidoClient;
import com.envio.envio.webClient.UsuarioClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnvioServiceTest {

    @Mock
    private EnvioRepository repository;

    @Mock
    private UsuarioClient usuarioClient;

    @Mock
    private PedidoClient pedidoClient;

    @InjectMocks
    private EnvioService envioService;

    private Envio envio;
    private EnvioRequest envioRequest;

    @BeforeEach
    void setUp() {
        envio = new Envio(1L, 100L, 200L, new Date(), "Avenida Siempre Viva 742", "En preparacion");

        envioRequest = new EnvioRequest();
        envioRequest.setIdPedido(100L);
        envioRequest.setIdUsuario(200L);
        envioRequest.setDireccion("Avenida Siempre Viva 742");
        envioRequest.setEstado("En preparacion");
    }

    @AfterEach
    void tearDown() {
        // Limpiar el contexto después de cada prueba para no afectar a otras
        RequestContextHolder.resetRequestAttributes();
    }

    // Método auxiliar para simular el Header de Authorization
    private void simularContextoHttpConToken() {
        var request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer token-de-prueba");
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
    }

    @Test
    void testListar() {
        var envios = List.of(envio);
        when(repository.findAll()).thenReturn(envios);

        var resultado = envioService.listar();

        assertFalse(resultado.isEmpty());
        assertEquals(1, resultado.size());
        verify(repository, times(1)).findAll();
    }

    @Test
    void testGuardar_ConExito() {
        simularContextoHttpConToken(); // Simulamos el token para pasar la validación

        var mockUsuario = Map.<String, Object>of("id", 200L, "nombre", "Homero");
        var mockPedido = Map.<String, Object>of("id", 100L, "total", 5000);

        // Simulamos que los clientes Feign/WebClient encuentran los registros
        when(usuarioClient.obtenerUsuarioId(eq(200L), anyString())).thenReturn(mockUsuario);
        when(pedidoClient.obtenerPedidoId(eq(100L), anyString())).thenReturn(mockPedido);

        when(repository.save(any(Envio.class))).thenReturn(envio);

        var resultado = envioService.guardar(envioRequest);

        assertNotNull(resultado);
        assertEquals("En preparacion", resultado.getEstado());
        verify(repository, times(1)).save(any(Envio.class));
    }

    @Test
    void testGuardar_LanzaExcepcionSinToken() {
        // No configuramos el RequestContextHolder a propósito

        var excepcion = assertThrows(RuntimeException.class, () -> {
            envioService.guardar(envioRequest);
        });

        assertEquals("Acceso denegado: No se proporcionó un token de autorización", excepcion.getMessage());
        verify(repository, never()).save(any());
    }

    @Test
    void testBuscarPorId_ConExito() {
        when(repository.findById(1L)).thenReturn(Optional.of(envio));

        var resultado = envioService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    void testBuscarPorId_NoEncontradoLanzaExcepcion() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EnvioNoEncontradoException.class, () -> {
            envioService.buscarPorId(99L);
        });
    }

    @Test
    void testActualizar_ConExito() {
        simularContextoHttpConToken();

        var requestActualizacion = new EnvioRequest();
        requestActualizacion.setDireccion("Calle Falsa 123");
        requestActualizacion.setEstado("En camino");

        when(repository.findById(1L)).thenReturn(Optional.of(envio));
        when(repository.save(any(Envio.class))).thenReturn(envio); // Retorna la misma instancia ya mutada

        var resultado = envioService.actualizar(1L, requestActualizacion);

        assertNotNull(resultado);
        assertEquals("Calle Falsa 123", envio.getDireccion()); // Verificamos que se mutó el objeto recuperado
        assertEquals("En camino", envio.getEstado());
        verify(repository, times(1)).save(envio);
    }

    @Test
    void testEliminar_ConExito() {
        when(repository.findById(1L)).thenReturn(Optional.of(envio));
        doNothing().when(repository).delete(envio);

        assertDoesNotThrow(() -> envioService.eliminar(1L));
        verify(repository, times(1)).delete(envio);
    }
}