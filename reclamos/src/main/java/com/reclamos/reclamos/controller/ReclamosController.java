package com.reclamos.reclamos.controller;

import com.reclamos.reclamos.dto.ReclamoRequest;
import com.reclamos.reclamos.service.ReclamoService;
import com.reclamos.reclamos.model.Reclamos;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reclamos")
@Tag(name = "Reclamos",description = "Operaciones r+elacionadas con los reclamos")
public class ReclamosController {

    @Autowired
    private ReclamoService reclamoService;


    @GetMapping
    @Operation(summary = "Obtener todos los reclamos",description = "listar los reclamos")
    public List<Reclamos> listar(){
        return reclamoService.listarReclamos();
    }

    @PostMapping
    @Operation(summary = "Agregar un reclamo",description = "Agregar un reclamo")
    public ResponseEntity<Reclamos> agregarReclamos(
            @Valid @RequestBody ReclamoRequest request) {
        Reclamos nuevoReclamo = reclamoService.agregarReclamo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoReclamo);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar reclamo",description = "Actualizar un reclamo ")
    public ResponseEntity<Reclamos> actualizarReclamos(
            @PathVariable Long id,
            @RequestBody ReclamoRequest request){
         Reclamos actualizado = reclamoService.actualizarReclamo(id,request);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = " Eliminar Reclamo",description = "Eliminar un reclamo")
    public ResponseEntity<?> eliminarReclamos(@PathVariable Long id){
        reclamoService.eliminarReclamo(id);
        return ResponseEntity.ok("El reclamo con id" + id + "fue eliminado correctamente");
    }








}
