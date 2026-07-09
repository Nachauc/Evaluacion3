package com.resena.resena.controller;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.resena.resena.dto.ResenaRequest;
import com.resena.resena.model.Resena;
import com.resena.resena.service.ResenaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

@WebMvcTest(ResenaController.class)
public class resenaControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ResenaService resenaService;

    private ObjectMapper objectMapper;

    private Resena resena;
    private ResenaRequest resenaRequest;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();

        resena = new Resena();
        resena.setId(1L);
        resena.setIdProducto(100L);
        resena.setIdUsuario(50L);
        resena.setEstrellas(5);
        resena.setComentario("Excelente producto, llego de pana banana");

        resenaRequest = new ResenaRequest();
        resenaRequest.setIdProducto(100L);
        resenaRequest.setIdUsuario(50L);
        resenaRequest.setEstrellas(5);
        resenaRequest.setComentario("la mejor compra me salvaron");
    }


    @Test
    public void listarResenas_CuandoExistenResenas_RetornaListaY200() throws Exception {

        List<Resena> lista = List.of(resena);
        when(resenaService.listar()).thenReturn(lista);

        mockMvc.perform(get("/api/v1/resenas"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].idProducto").value(100))
                .andExpect(jsonPath("$[0].estrellas").value(5))
                .andExpect(jsonPath("$[0].comentario").value("Excelente producto, llego de pana banana"));
    }

    @Test
    public void listarResenas_CuandoNoExistenResenas_Retorna404NotFound() throws Exception {
        when(resenaService.listar()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/resenas"))
                .andExpect(status().isNotFound());
    }

    @Test
    public void buscarPorId_CuandoResenaExiste_RetornaResenaY200() throws Exception {
        when(resenaService.buscarPorId(1L)).thenReturn(resena);
        mockMvc.perform(get("/api/v1/resenas/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.comentario").value("Excelente producto, llego de pana banana"));
    }


    @Test
    public void crearResena_ConDatosValidos_RetornaResenaCreadaY201() throws Exception {
        String tokenSimulado = "contraseña segura123";
        when(resenaService.crearResena(any(ResenaRequest.class), eq(tokenSimulado))).thenReturn(resena);
        mockMvc.perform(post("/api/v1/resenas")
                        .header("Authorization", tokenSimulado)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(resenaRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.estrellas").value(5));
    }

    @Test
    public void actualizarResena_ConDatosValidos_RetornaResenaActualizadaY200() throws Exception {
        when(resenaService.actualizarResena(eq(1L), any(ResenaRequest.class))).thenReturn(resena);
        mockMvc.perform(put("/api/v1/resenas/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(resenaRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.comentario").value("Excelente producto, llego de pana banana"));


    }
    @Test
    public void eliminarResena_CuandoExiste_Retorna204NoContent() throws Exception {
        doNothing().when(resenaService).eliminarResena(1L);
        mockMvc.perform(delete("/api/v1/resenas/{id}", 1L))
                .andExpect(status().isNoContent());
    }


}
