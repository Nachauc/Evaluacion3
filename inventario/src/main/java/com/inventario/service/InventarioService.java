package com.inventario.service;

import com.inventario.dto.InventarioRequest;
import com.inventario.model.Inventario;
import com.inventario.repository.InventarioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InventarioService {
    @Autowired
    private InventarioRepository inventarioRepository;

    @Transactional
    public Inventario crearInventario(InventarioRequest request) {
        inventarioRepository.findByIdProducto(request.getIdProducto())
                .ifPresent(i -> {
                    throw new RuntimeException("El producto con ID " +  request.getIdProducto() + " ya tiene un inventario asignado.");
                });

        Inventario nuevoInventario = new Inventario();
        nuevoInventario.setIdProducto(request.getIdProducto());
        nuevoInventario.setStockDisponible(request.getStockDisponible());

        return inventarioRepository.save(nuevoInventario);
    }

    @Transactional(readOnly = true)
    public List<Inventario> listarInventarios() {
        return inventarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Inventario buscarPorIdProducto(long idProducto) {
        return inventarioRepository.findByIdProducto(idProducto)
                .orElseThrow(() -> new RuntimeException("El producto con ID " +  idProducto + " no se encontro con inventario asignado."));
    }

    @Transactional
    public Inventario actualizarInventario(long idProducto, InventarioRequest request) {
        Inventario inventarioExistente = buscarPorIdProducto(idProducto);

        inventarioExistente.setStockDisponible(request.getStockDisponible());
        return inventarioRepository.save(inventarioExistente);

    }
    @Transactional
    public Inventario modificarStock(Long idProducto, Integer cantidad) {
        Inventario inventario = buscarPorIdProducto(idProducto);

        int nuevoStock = inventario.getStockDisponible() + cantidad;

        if(nuevoStock < 0) {
            throw new RuntimeException("No hay suficiente stock disponible para el producto.");
        }

        inventario.setStockDisponible(nuevoStock);
        return inventarioRepository.save(inventario);
    }

    @Transactional
    public void eliminarInventario(Long idProducto) {
        Inventario inventario = buscarPorIdProducto(idProducto);
        inventarioRepository.delete(inventario);
    }


}
