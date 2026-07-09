package com.productos.service;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import com.productos.dto.ProductoRequest;
import com.productos.model.Producto;
import com.productos.repository.ProductoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
public class ProductosServiceTest {
    @Autowired
    private ProductoService productoService;

    @MockBean
    private ProductoRepository productoRepository;

    private Producto producto;
    private ProductoRequest request;
    @BeforeEach
    void setUp() {
        producto = new Producto();
        producto.setId(1L);
        producto.setNombre("Teclado Mecanico");
        producto.setPrecio(45000);
        producto.setDescripcion("Teclado RGB gamer");
        producto.setCategoria("Perifericos");

        request = new ProductoRequest();
        request.setNombre("Teclado Mecanico");
        request.setPrecio(45000);
        request.setDescripcion("Teclado RGB gamer");
        request.setCategoria("Perifericos");
    }

    @Test
    public void ListarTodos() {
        when(productoRepository.findAll()).thenReturn(List.of(producto));
        List<Producto> resultado = productoService.listarTodos();
        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Teclado Mecanico", resultado.get(0).getNombre());
        verify(productoRepository, times(1)).findAll();
    }

    @Test
    public void BuscarPorId_CuandoExiste() {
        Long id = 1L;
        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));
        Producto found = productoService.buscarPorId(id);
        assertNotNull(found);
        assertEquals(id, found.getId());
        verify(productoRepository, times(1)).findById(id);
    }

    @Test
    public void BuscarPorId_CuandoNoExiste_LanzaException() {
        Long id = 99L;
        when(productoRepository.findById(id)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> {
            productoService.buscarPorId(id);
        });
        verify(productoRepository, times(1)).findById(id);
    }

    @Test
    public void CrearDesdeRequest() {
        when(productoRepository.save(any(Producto.class))).thenReturn(producto);
        Producto saved = productoService.crearDesdeRequest(request);
        assertNotNull(saved);
        assertEquals("Teclado Mecanico", saved.getNombre());
        assertEquals(45000, saved.getPrecio());
        verify(productoRepository, times(1)).save(any(Producto.class));
    }

    @Test
    public void Actualizar_CuandoExiste() {
        Long id = 1L;
        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));
        when(productoRepository.save(any(Producto.class))).thenReturn(producto);
        Producto actual = productoService.actualizar(id, request);
        assertNotNull(actual);
        verify(productoRepository, times(1)).findById(id);
        verify(productoRepository, times(1)).save(any(Producto.class));
    }

    @Test
    public void Eliminar_CuandoExiste() {
        Long id = 1L;
        when(productoRepository.findById(id)).thenReturn(Optional.of(producto));
        doNothing().when(productoRepository).delete(any(Producto.class));
        productoService.eliminar(id);
        verify(productoRepository, times(1)).findById(id);
        verify(productoRepository, times(1)).delete(any(Producto.class));
    }

}
