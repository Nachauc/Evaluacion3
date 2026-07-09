package com.envio.envio.controller;

import com.envio.envio.dto.EnvioRequest;
import com.envio.envio.model.Envio;
import com.envio.envio.service.EnvioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/envios")
@Tag(name = "Envios",description = "Operaciones relacionadas con los Envios")
public class EnvioController {
    @Autowired
    private EnvioService service;

    @GetMapping
    @Operation(summary = "Obtener todos los envios",description = "lista todos los envios")
    public ResponseEntity<List<Envio>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    @Operation(summary = "Crear envios",description = "Crear envios")
    public ResponseEntity<Envio> crear(@RequestBody @Valid EnvioRequest request) {
        return ResponseEntity.ok(service.guardar(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar los envios",description = "Buscar los envios")
    public ResponseEntity<Envio> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar los envios ",description = "Actualizar los envios ")
    public ResponseEntity<Envio> actualizar(@PathVariable Long id, @RequestBody EnvioRequest request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar los envios",description = "Eliminar los envios")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }


}