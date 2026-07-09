package puntos.puntos.controllerTest;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import puntos.puntos.controller.PuntosController;
import puntos.puntos.model.Puntos;
import puntos.puntos.service.PuntosService;
import java.util.Date;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
@WebMvcTest(PuntosController.class)
public class PuntosControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PuntosService puntosService;

    @Autowired
    private ObjectMapper objectMapper;

    private Puntos puntos;

    @BeforeEach
    void setUp() {

        puntos = new Puntos();
        puntos.setIdUsuario(1L);
        puntos.setCantidad(100L);
        puntos.setVencimiento(new Date());
    }

    @Test
    public void PuntosActuales() throws Exception {

        when(puntosService.puntosActuales(1L)).thenReturn(100L);

        mockMvc.perform(get("/api/v1/puntos/verpuntos")
                        .param("idUsuario", "1"))
                .andExpect(status().isOk())
                .andExpect(content().string("100"));
    }

    @Test
    public void AcumularPorCompra() throws Exception {
        Long idUsuario = 1L;
        Long cantidad = 50L;

        doNothing().when(puntosService).acumularPorCompra(idUsuario, cantidad);

        mockMvc.perform(post("/api/v1/puntos/acumularpuntos")
                        .param("idUsuario", idUsuario.toString())
                        .param("cantidad", cantidad.toString()))
                .andExpect(status().isOk());
        verify(puntosService, times(1)).acumularPorCompra(idUsuario, cantidad);
    }

    @Test
    public void CanjearPuntos_Exitoso() throws Exception {
        Long idUsuario = 1L;
        Long cantidad = 30L;

        when(puntosService.canjearPuntos(idUsuario, cantidad)).thenReturn(true);

        mockMvc.perform(post("/api/v1/puntos/canjearpuntos")
                        .param("idUsuario", idUsuario.toString())
                        .param("cantidad", cantidad.toString()))
                .andExpect(status().isOk())
                .andExpect(content().string("Puntos canjeados correctamente"));
    }

    @Test
    public void CanjearPuntos_Insuficientes() throws Exception {
        Long idUsuario = 1L;
        Long cantidad = 500L;

        when(puntosService.canjearPuntos(idUsuario, cantidad)).thenReturn(false);

        mockMvc.perform(post("/api/v1/puntos/canjearpuntos")
                        .param("idUsuario", idUsuario.toString())
                        .param("cantidad", cantidad.toString()))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("No se pudo hacer el canje de sus puntos"));
    }
}
