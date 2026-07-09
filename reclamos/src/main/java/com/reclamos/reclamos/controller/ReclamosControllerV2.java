package com.reclamos.reclamos.controller;

import com.reclamos.reclamos.assembler.ReclamoModelAssembler;
import com.reclamos.reclamos.dto.ReclamoRequest;
import com.reclamos.reclamos.model.Reclamos;
import com.reclamos.reclamos.service.ReclamoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
@RestController
@RequestMapping("/api/v2/reclamos")
public class ReclamosControllerV2 {

    @Autowired
    ReclamoService reclamoService;

    @Autowired
    ReclamoModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Reclamos>> getAllCarreras() {
        List<EntityModel<Reclamos>> reclamos = reclamoService.listarReclamos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());
        return CollectionModel.of(reclamos,
                linkTo(methodOn(ReclamosControllerV2.class).getAllCarreras()).withSelfRel());
    }

    @GetMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Reclamos> getCarreraByCodigo(@PathVariable Long codigo) {
        Reclamos reclamos = reclamoService.buscarReclamoPorId(codigo);
        return assembler.toModel(reclamos);
    }

    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Reclamos>> createCarrera(@RequestBody ReclamoRequest reclamos) {
        Reclamos newReclamos = reclamoService.agregarReclamo(reclamos);
        return ResponseEntity
                .created(linkTo(methodOn(ReclamosControllerV2.class).getCarreraByCodigo(newReclamos.getId())).toUri())
                .body(assembler.toModel(newReclamos));
    }

    @PutMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Reclamos>> updateCarrera(@PathVariable Long codigo, @Valid @RequestBody ReclamoRequest request) {
        Reclamos updateReclamos = reclamoService.actualizarReclamo(codigo, request);
        return ResponseEntity
                .ok(assembler.toModel(updateReclamos));
    }

    @DeleteMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<?> deleteCarrera(@PathVariable Long codigo) {
        reclamoService.eliminarReclamo(codigo);
        return ResponseEntity.noContent().build();
    }
}
