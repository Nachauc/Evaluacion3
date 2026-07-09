package com.inventario.controller;

import com.inventario.dto.InventarioRequest;
import com.inventario.model.Inventario;
import com.inventario.service.InventarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventario")
@Tag(name = "Inventaio", description = "Operaciones relacionadas con el inventario")
public class InventarioController {
    @Autowired
    private InventarioService inventarioService;

    @GetMapping
    @Operation(summary = "Obtener todo el inventario", description = "Lista todos los productos registrados en el inventario")
    public ResponseEntity<List<Inventario>> listarInventarios() {
        List<Inventario> inventarios = inventarioService.listarInventarios();
        if (inventarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(inventarios);
    }

    @GetMapping("/productos/{idProducto}")
    @Operation(summary = "Buscar inventario por producto",
            description = "Busca y retorna el registro de stock usando la ID del producto")
    public ResponseEntity<Inventario> buscarPorIdProducto(@PathVariable Long idProducto) {
        Inventario inventario = inventarioService.buscarPorIdProducto(idProducto);
        return ResponseEntity.ok(inventario);
    }

    @PostMapping
    @Operation(summary = "Crear un registro de inventario",
            description = "Crea y guarda el stock inicial de un producto")
    public ResponseEntity<Inventario> guardar(@Valid @RequestBody InventarioRequest request) {
        Inventario nuevoInventario = inventarioService.crearInventario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoInventario);
    }

    @PutMapping("/productos/{idProducto}")
    @Operation(summary = "Actualizar inventario ", description = "Busca el inventario por su ID para poder editar sus datos")
    public ResponseEntity<Inventario> actualizar(@PathVariable Long idProducto, @Valid @RequestBody InventarioRequest request) {
        Inventario inventarioActualizado = inventarioService.actualizarInventario(idProducto, request);
        return ResponseEntity.ok(inventarioActualizado);
    }

    @PutMapping("/productos/{idProducto}/modificar")
    @Operation(summary = "Modificar stock del producto", description = "Suma o resta una cantidad en el stock disponible")
    public ResponseEntity<Inventario> modificarStock(@PathVariable Long idProducto, @RequestParam Integer cantidad) {
        Inventario inventarioModificado = inventarioService.modificarStock(idProducto, cantidad);
        return ResponseEntity.ok(inventarioModificado);
    }

    @DeleteMapping("/productos/{idProducto}")
    @Operation(summary = "Eliminar inventario", description = "Busca el registro de inventario mediante la ID del producto y lo elimina")
    public ResponseEntity<Void> eliminarStock(@PathVariable Long idProducto) {
        inventarioService.eliminarInventario(idProducto);
        return ResponseEntity.noContent().build();
    }


}
