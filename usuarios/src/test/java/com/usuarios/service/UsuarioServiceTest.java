package com.usuarios.service;

import org.springframework.boot.test.context.SpringBootTest;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import com.usuarios.dto.UsuarioRequest;
import com.usuarios.exception.UsuarioNoEncontradoException;
import com.usuarios.model.Usuario;
import com.usuarios.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.List;
import java.util.Optional;

@SpringBootTest
public class UsuarioServiceTest {

    @Autowired
    private UsuarioService usuarioService;

    @MockBean
    private UsuarioRepository usuarioRepository;

    private Usuario usuario;
    private UsuarioRequest request;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Usuario 1");
        usuario.setCorreo("papitabebe123@gmail.com");
        usuario.setPassword("12345");
        usuario.setTipoDeUsuario("cliente");


        request = new UsuarioRequest();
        request.setNombre("Usuario nuevo");
        request.setCorreo("nuevo@gmail.com");
        request.setPassword("54321");
        request.setTipoDeUsuario("cliente");
    }

    @Test
    public void ListarTodos() {

        when(usuarioRepository.findAll()).thenReturn(List.of(usuario));
        List<Usuario> usuarios = usuarioService.listarTodos();

        assertNotNull(usuarios);
        assertEquals(1, usuarios.size());
        assertEquals("Usuario 1", usuarios.get(0).getNombre());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    public void BuscarPorId_CuandoExiste() {

        Long id = 1L;
        when(usuarioRepository.findById(id)).thenReturn(Optional.of(usuario));


        Usuario found = usuarioService.buscarPorId(id);

        assertNotNull(found);
        assertEquals(id, found.getId());
        verify(usuarioRepository, times(1)).findById(id);
    }
    @Test
    public void BuscarPorId_CuandoNoExiste_LanzaException() {

        Long id = 99L;
        when(usuarioRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(UsuarioNoEncontradoException.class, () -> {
            usuarioService.buscarPorId(id);
        });
        verify(usuarioRepository, times(1)).findById(id);
    }
    @Test
    public void CrearDesdeRequest() {
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);
        Usuario saved = usuarioService.crearDesdeRequest(request);
        assertNotNull(saved);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }

    @Test
    public void Actualizar() {
        Long id = 1L;
        when(usuarioRepository.findById(id)).thenReturn(Optional.of(usuario));
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario actual = usuarioService.actualizar(id, request);

        assertNotNull(actual);
        verify(usuarioRepository, times(1)).findById(id);
        verify(usuarioRepository, times(1)).save(any(Usuario.class));
    }
    @Test
    public void Eliminar() {

        Long id = 1L;
        when(usuarioRepository.findById(id)).thenReturn(Optional.of(usuario));
        doNothing().when(usuarioRepository).delete(usuario);

        usuarioService.eliminar(id);
        verify(usuarioRepository, times(1)).findById(id);
        verify(usuarioRepository, times(1)).delete(usuario);
    }
    @Test
    public void SimularError() {
        assertThrows(RuntimeException.class, () -> {
            usuarioService.simularError();
        });
    }




}
