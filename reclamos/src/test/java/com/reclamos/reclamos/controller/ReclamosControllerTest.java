package com.reclamos.reclamos.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.reclamos.reclamos.dto.ReclamoRequest;
import com.reclamos.reclamos.model.Reclamos;
import com.reclamos.reclamos.service.ReclamoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Date;
import java.util.List;

@WebMvcTest(ReclamosController.class)
public class ReclamosControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReclamoService reclamoService;

    @Autowired
    private ObjectMapper objectMapper;

    private Reclamos reclamo;
    private ReclamoRequest request;

    @BeforeEach
    void setUp() {
        reclamo = new Reclamos();
        reclamo.setId(1L);
        reclamo.setNombreUsuario("Juan Perez");
        reclamo.setFechaReclamo(new Date());
        reclamo.setDescripcionReclamo("El producto no llego");
        reclamo.setPedidoId(500L);



        request = new ReclamoRequest();
        request.setNombreUsuario("Juan Perez");
        request.setDescripcionReclamo("El producto no llego");
        request.setPedidoId(500L);
    }
    @Test
    public void Listar() throws Exception {
        when(reclamoService.listarReclamos()).thenReturn(List.of(reclamo));
        mockMvc.perform(get("/api/v1/reclamos"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].nombreUsuario").value("Juan Perez"))
                .andExpect(jsonPath("$[0].descripcionReclamo").value("El producto no llego"));

        verify(reclamoService, times(1)).listarReclamos();
    }
    @Test
    public void AgregarReclamos() throws Exception {
        when(reclamoService.agregarReclamo(any(ReclamoRequest.class))).thenReturn(reclamo);
        mockMvc.perform(post("/api/v1/reclamos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.nombreUsuario").value("Juan Perez"));

        verify(reclamoService, times(1)).agregarReclamo(any(ReclamoRequest.class));
    }

    @Test
    public void ActualizarReclamos() throws Exception {
        Long id = 1L;
        when(reclamoService.actualizarReclamo(eq(id), any(ReclamoRequest.class))).thenReturn(reclamo);
        mockMvc.perform(put("/api/v1/reclamos/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L));

        verify(reclamoService, times(1)).actualizarReclamo(eq(id), any(ReclamoRequest.class));
    }
    @Test
    public void EliminarReclamos() throws Exception {
        Long id = 1L;
        doNothing().when(reclamoService).eliminarReclamo(id);

        mockMvc.perform(delete("/api/v1/reclamos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(content().string("El reclamo con id" + id + "fue eliminado correctamente"));

        verify(reclamoService, times(1)).eliminarReclamo(id);
    }


}
