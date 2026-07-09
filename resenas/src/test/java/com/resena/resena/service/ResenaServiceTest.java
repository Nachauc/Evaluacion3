package com.resena.resena.service;
import com.resena.resena.dto.ResenaRequest;
import com.resena.resena.exception.ResenaNoEncontradaException;
import com.resena.resena.model.Resena;
import com.resena.resena.repository.ResenaRepository;
import com.resena.resena.webclient.ProductoClient;
import com.resena.resena.webclient.UsuarioClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class ResenaServiceTest {
    @Autowired
    private ResenaService resenaService;

    @MockBean
    private ResenaRepository resenaRepository;

    @MockBean
    private UsuarioClient usuarioClient;

    @MockBean
    private ProductoClient productoClient;
    private Resena resena;
    private ResenaRequest resenaRequest;

    @BeforeEach
    void setUp() {
        resena = new Resena();
        resena.setId(1L);
        resena.setIdProducto(100L);
        resena.setIdUsuario(50L);
        resena.setEstrellas(5);
        resena.setComentario("Excelente producto, muy recomendado.");

        resenaRequest = new ResenaRequest();
        resenaRequest.setIdProducto(100L);
        resenaRequest.setIdUsuario(50L);
        resenaRequest.setEstrellas(5);
        resenaRequest.setComentario("Excelente producto, muy recomendado.");
    }
    @Test
    public void Listar() {
        when(resenaRepository.findAll()).thenReturn(List.of(resena));

        List<Resena> resultado = resenaService.listar();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        verify(resenaRepository, times(1)).findAll();
    }
    @Test
    public void BuscarPorId_CuandoExiste() {
        Long id = 1L;
        when(resenaRepository.findById(id)).thenReturn(Optional.of(resena));

        Resena found = resenaService.buscarPorId(id);

        assertNotNull(found);
        assertEquals(id, found.getId());
        verify(resenaRepository, times(1)).findById(id);
    }

    @Test
    public void BuscarPorId_CuandoNoExiste_LanzaResenaNoEncontradaException() {
        Long id = 99L;
        when(resenaRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(ResenaNoEncontradaException.class, () -> {
            resenaService.buscarPorId(id);
        });
    }
    @Test
    public void CrearResena_CuandoUsuarioYProductoExisten_GuardaExitosamente() {
        String token = "contraseña segura123";

        when(usuarioClient.obtenerUsuarioId(50L, token)).thenReturn(Map.of("id", 50L, "nombre", "Juan"));
        when(productoClient.obtenerProductoId(100L)).thenReturn(Map.of("id", 100L, "nombre", "pc"));

        when(resenaRepository.save(any(Resena.class))).thenReturn(resena);

        Resena saved = resenaService.crearResena(resenaRequest, token);

        assertNotNull(saved);
        assertEquals(5, saved.getEstrellas());
        verify(usuarioClient, times(1)).obtenerUsuarioId(50L, token);
        verify(productoClient, times(1)).obtenerProductoId(100L);
        verify(resenaRepository, times(1)).save(any(Resena.class));
    }

    @Test
    public void CrearResena_CuandoUsuarioNoExiste_LanzaRuntimeException() {
        String token = "contraseña segura123";

        when(usuarioClient.obtenerUsuarioId(50L, token)).thenReturn(null);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            resenaService.crearResena(resenaRequest, token);
        });

        assertEquals("No se puede crear la reseña ,el usuario no existe.", exception.getMessage());
        verify(resenaRepository, never()).save(any(Resena.class));
    }

    @Test
    public void ActualizarResena_CuandoExiste() {
        Long id = 1L;
        when(resenaRepository.findById(id)).thenReturn(Optional.of(resena));
        when(resenaRepository.save(any(Resena.class))).thenReturn(resena);

        Resena actual = resenaService.actualizarResena(id,resenaRequest);

        assertNotNull(actual);
        verify(resenaRepository, times(1)).findById(id);
        verify(resenaRepository, times(1)).save(any(Resena.class));
    }
    @Test
    public void EliminarResena_CuandoExiste() {
        Long id = 1L;
        when(resenaRepository.findById(id)).thenReturn(Optional.of(resena));
        doNothing().when(resenaRepository).delete(any(Resena.class));

        resenaService.eliminarResena(id);

        verify(resenaRepository, times(1)).findById(id);
        verify(resenaRepository, times(1)).delete(any(Resena.class));
    }


}
