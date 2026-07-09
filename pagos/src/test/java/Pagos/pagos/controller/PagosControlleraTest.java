package Pagos.pagos.controller;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import Pagos.pagos.dto.PagoRequest;
import Pagos.pagos.model.Pago;
import Pagos.pagos.service.PagoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDateTime;
import java.util.List;
@WebMvcTest(PagoController.class)
public class PagosControlleraTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PagoService pagoService;

    private ObjectMapper objectMapper;

    private Pago pago;
    private PagoRequest request;

    @BeforeEach
    void setUp() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        pago = new Pago();
        pago.setId(1L);
        pago.setPedidoId(500L);
        pago.setMonto(25000.0);
        pago.setMetodoPago("credito");
        pago.setEstado("APROBADO");
        pago.setTransaccionExternaId("UwU banco12345");
        pago.setFechaPago(LocalDateTime.now());

        request = new PagoRequest();
        request.setPedidoId(500L);
        request.setMonto(25000.0);
        request.setMetodoPago("credito");
    }

    @Test
    public void CrearPago_ConDatosValidos_RetornaPagoYStatus201() throws Exception {
        when(pagoService.procesarPago(any(PagoRequest.class))).thenReturn(pago);
        mockMvc.perform(post("/api/pagos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.estado").value("APROBADO"))
                .andExpect(jsonPath("$.monto").value(25000.0));

        verify(pagoService, times(1)).procesarPago(any(PagoRequest.class));
    }

    @Test
    public void ListarPagos() throws Exception {
        when(pagoService.listarTodos()).thenReturn(List.of(pago));
        mockMvc.perform(get("/api/pagos"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].metodoPago").value("credito"));

        verify(pagoService, times(1)).listarTodos();
    }

    @Test
    public void BuscarPorId_CuandoExiste_RetornaPagoYStatus200() throws Exception {
        Long id = 1L;
        when(pagoService.obtenerPorId(id)).thenReturn(pago);
        mockMvc.perform(get("/api/pagos/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.transaccionExternaId").value("UwU banco12345"));

        verify(pagoService, times(1)).obtenerPorId(id);
    }
    @Test
    public void BuscarPorId_CuandoNoExiste_RetornaStatus404() throws Exception {
        Long id = 99L;
        when(pagoService.obtenerPorId(id)).thenReturn(null);
        mockMvc.perform(get("/api/pagos/{id}", id))
                .andExpect(status().isNotFound());

        verify(pagoService, times(1)).obtenerPorId(id);
    }



}
