package com.usuarios.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.usuarios.dto.UsuarioRequest;
import com.usuarios.model.Usuario;
import com.usuarios.service.UsuarioService;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@WebMvcTest(UsuarioController.class)
public class UsuarioControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UsuarioService  usuarioService;

    @Autowired
    private ObjectMapper objectMapper;

    private Usuario usuario;
    private UsuarioRequest usuarioRequest;

    @BeforeEach
    void setUp() {
        usuario  = new Usuario();
        usuario.setId(1L);
        usuario.setNombre("Usuario 1");
        usuario.setCorreo("papitabebe123@gmail.com");
        usuario.setPassword("12345");
        usuario.setTipoDeUsuario("cliente");

        usuarioRequest = new UsuarioRequest();
        usuarioRequest.setNombre("Usuario 1");
        usuarioRequest.setCorreo("papitabebe123@gmail.com");
        usuarioRequest.setPassword("12345");
        usuarioRequest.setTipoDeUsuario("cliente");





    }



    @Test
    public void listarUsuario_CuandoExistenUsuarios_RetornaListaY200() throws Exception{
        List<Usuario> lista = List.of(usuario);
        when(usuarioService.listarTodos()).thenReturn(lista);

        mockMvc.perform(get("/api/v1/usuarios"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].nombre").value("Usuario 1"));


    }

    @Test
    public void listarUsuario_CuandoNoExistenUsuarios_Retorna204NoContent() throws Exception{
        when(usuarioService.listarTodos()).thenReturn(List.of());
        mockMvc.perform(get("/api/v1/usuarios"))
                .andExpect(status().isNoContent());
    }

    @Test
    public void buscarPorId_CuandoUsuarioExiste_RetornaUsuarioY200() throws Exception{
        when(usuarioService.buscarPorId(1L)).thenReturn(usuario);
        mockMvc.perform(get("/api/v1/usuarios/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.nombre").value("Usuario 1"));


    }

    @Test
    public void guardarUsuario_ConDatosValidos_RetornaUsuarioGuardadoY201() throws Exception {
        when(usuarioService.crearDesdeRequest(any(UsuarioRequest.class))).thenReturn(usuario);

        mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuarioRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Usuario 1"));
    }

    @Test
    public void actualizarUsuario_ConDatosValidos_RetornaUsuarioActualizadoY200() throws Exception {
        when(usuarioService.actualizar(eq(1L), any(UsuarioRequest.class))).thenReturn(usuario);

        mockMvc.perform(put("/api/v1/usuarios/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(usuarioRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

    }

    @Test
    public void eliminarUsuario_CuandoExiste_Retorna204NoContent() throws Exception {
        doNothing().when(usuarioService).eliminar(1L);


        mockMvc.perform(delete("/api/v1/usuarios/{id}", 1L))
                .andExpect(status().isNoContent());
    }

    @Test
    public void simularError_CuandoSeInvoca_LanzaExcepcionYRetornaError() throws Exception {
        doThrow(new RuntimeException("Error simulado")).when(usuarioService).simularError();

        mockMvc.perform(get("/api/v1/usuarios/error"))
                .andExpect(status().isInternalServerError());
    }







}
