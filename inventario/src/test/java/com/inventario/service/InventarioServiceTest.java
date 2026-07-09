package com.inventario.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import com.inventario.dto.InventarioRequest;
import com.inventario.model.Inventario;
import com.inventario.repository.InventarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class InventarioServiceTest {
    @InjectMocks
    private InventarioService inventarioService;
    @Mock
    private InventarioRepository inventarioRepository;

    private Inventario inventario;
    private InventarioRequest request;

    @BeforeEach
    void setUp() {
        inventario = new Inventario();
        inventario.setId(1L);
        inventario.setIdProducto(100L);
        inventario.setStockDisponible(50);

        request = new InventarioRequest();
        request.setIdProducto(100L);
        request.setStockDisponible(50);
    }

    @Test
    public void CrearInventario_CuandoNoExiste_GuardaCorrectamente() {
        when(inventarioRepository.findByIdProducto(100L)).thenReturn(Optional.empty());
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventario);

        Inventario resultado = inventarioService.crearInventario(request);

        assertNotNull(resultado);
        assertEquals(100L, resultado.getIdProducto());
        assertEquals(50, resultado.getStockDisponible());
        verify(inventarioRepository, times(1)).save(any(Inventario.class));
    }

    @Test
    public void CrearInventario_CuandoYaExiste_LanzaException() {
        when(inventarioRepository.findByIdProducto(100L)).thenReturn(Optional.of(inventario));

        assertThrows(RuntimeException.class, () -> inventarioService.crearInventario(request));
        verify(inventarioRepository, never()).save(any(Inventario.class));
    }

    @Test
    public void ListarInventarios_RetornaTodos() {
        when(inventarioRepository.findAll()).thenReturn(List.of(inventario));

        List<Inventario> resultado = inventarioService.listarInventarios();

        assertEquals(1, resultado.size());
        verify(inventarioRepository, times(1)).findAll();
    }

    @Test
    public void BuscarPorIdProducto_CuandoExiste_RetornaInventario() {
        when(inventarioRepository.findByIdProducto(100L)).thenReturn(Optional.of(inventario));

        Inventario resultado = inventarioService.buscarPorIdProducto(100L);

        assertEquals(100L, resultado.getIdProducto());
        verify(inventarioRepository, times(1)).findByIdProducto(100L);
    }

    @Test
    public void BuscarPorIdProducto_CuandoNoExiste_LanzaException() {
        when(inventarioRepository.findByIdProducto(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> inventarioService.buscarPorIdProducto(999L));
    }

    @Test
    public void ActualizarInventario_ActualizaStockCorrectamente() {
        when(inventarioRepository.findByIdProducto(100L)).thenReturn(Optional.of(inventario));
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventario);

        InventarioRequest nuevaData = new InventarioRequest();
        nuevaData.setIdProducto(100L);
        nuevaData.setStockDisponible(80);

        Inventario resultado = inventarioService.actualizarInventario(100L, nuevaData);

        assertEquals(80, resultado.getStockDisponible());
        verify(inventarioRepository, times(1)).save(any(Inventario.class));
    }

    @Test
    public void ModificarStock_ConCantidadNegativaValida_DescuentaStock() {
        when(inventarioRepository.findByIdProducto(100L)).thenReturn(Optional.of(inventario));
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventario);

        Inventario resultado = inventarioService.modificarStock(100L, -10);

        assertEquals(40, resultado.getStockDisponible());
        verify(inventarioRepository, times(1)).save(any(Inventario.class));
    }

    @Test
    public void ModificarStock_CuandoStockInsuficiente_LanzaException() {
        when(inventarioRepository.findByIdProducto(100L)).thenReturn(Optional.of(inventario));

        assertThrows(RuntimeException.class, () -> inventarioService.modificarStock(100L, -100));
        verify(inventarioRepository, never()).save(any(Inventario.class));
    }

    @Test
    public void EliminarInventario_CuandoExiste_Elimina() {
        when(inventarioRepository.findByIdProducto(100L)).thenReturn(Optional.of(inventario));
        doNothing().when(inventarioRepository).delete(any(Inventario.class));

        inventarioService.eliminarInventario(100L);

        verify(inventarioRepository, times(1)).delete(inventario);
    }
}