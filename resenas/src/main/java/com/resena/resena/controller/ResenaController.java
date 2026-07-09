package com.resena.resena.controller;

import com.resena.resena.dto.ResenaRequest;
import com.resena.resena.model.Resena;
import com.resena.resena.service.ResenaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/v1/resenas")
@Tag(name = "Reseñas", description = "Operaciones relacionadas con las reseñas")
public class ResenaController {

    @Autowired
    private ResenaService resenaService;

    @GetMapping
    @Operation(summary = "Obtener todas las reseñas", description = "Obtienes una lista de todas las carreras")
    public ResponseEntity<List<Resena>> listar() {
        List<Resena> resenas = resenaService.listar();
        if (resenas.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resenas);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar una reseña", description = "Buscas una reseña existente mediante su ID")
    public ResponseEntity<Resena> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(resenaService.buscarPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear una reseña", description = "Creas una reseña nueva en base a un Usuario y Producto ya existente.")
    public ResponseEntity<Resena> crearResena(@Valid @RequestBody ResenaRequest request,
                                              @RequestHeader("Authorization") String token) {
        Resena newResena = resenaService.crearResena(request, token);
        return new ResponseEntity<>(newResena, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una reseña", description = "Actualizas una reseña ya existente mediante un usuario y producto valido")
    public ResponseEntity<Resena> actualizarResena(@PathVariable Long id, @Valid @RequestBody ResenaRequest request) {
        return ResponseEntity.ok(resenaService.actualizarResena(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una reseña", description = "Eliminas una reseña ya existente")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        resenaService.eliminarResena(id);
        return ResponseEntity.noContent().build();
    }
}
