package com.pedidos.controller;

import com.pedidos.dto.PedidoRequest;
import com.pedidos.model.Pedido;
import com.pedidos.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController 
@RequestMapping("/api/v1/pedidos")
@Tag(name = "Pedidos",description = "Operaciones relacionadas con los pedidos.")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    @Operation(summary = "Obtener todos los pedidos",description = "Lista todos los pedidos")
    public ResponseEntity<List<Pedido>> listar(){
        List<Pedido> pedidos = pedidoService.listarPedidos();
        if (pedidos.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar un pedido",description = "Busca y retorna un pedido segun su ID")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id){return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear un pedido",description = "Crea y guarda un pedido")
    public ResponseEntity<Pedido> crear(@Valid @RequestBody PedidoRequest request) {
        Pedido nuevoPedido = pedidoService.guardarPedido(request);
        return new ResponseEntity<>(nuevoPedido, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un pedido", description = "Busca un pedido mediante su ID y lo elimina")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
