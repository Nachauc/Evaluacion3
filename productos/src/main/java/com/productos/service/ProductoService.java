package com.productos.service;

import com.productos.dto.ProductoRequest;
import com.productos.exception.PedidoNoEncontradoException;
import com.productos.model.Producto;
import com.productos.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class ProductoService {
    private static final Logger log =
            LoggerFactory.getLogger(ProductoService.class);

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> listarTodos() {
        log.info("Listando a todos los productos");
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Long id) {
        log.info("Buscando producto por id: {}", id);
        return productoRepository.findById(id)
                .orElseThrow(() ->
                        new PedidoNoEncontradoException("No se encontro al usuario con id" + id));
    }

    public Producto crearDesdeRequest(ProductoRequest request) {
        log.info("Iniciando proceso con el nombre del Producto: {}", request.getNombre());
        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setDescripcion(request.getDescripcion());
        producto.setCategoria(request.getCategoria());
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, ProductoRequest request){
        log.info("Actualizando producto con id: {}", id);
        Producto producto = buscarPorId(id);
        producto.setNombre(request.getNombre());
        producto.setPrecio(request.getPrecio());
        producto.setDescripcion(request.getDescripcion());
        producto.setCategoria(request.getCategoria());
        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        log.info("Eliminando producto con id: {}", id);
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
    }
}
