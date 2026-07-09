package com.resena.resena.controller;

import com.resena.resena.assembler.ResenaModelAssembler;
import com.resena.resena.dto.ResenaRequest;
import com.resena.resena.model.Resena;
import com.resena.resena.service.ResenaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
@RestController
@RequestMapping("/api/v2/resenas")
public class ResenaControllerV2 {
    @Autowired
    private ResenaService resenaService;

    @Autowired
    private ResenaModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Resena>> getAllResenas() {
        List<EntityModel<Resena>> resenas = resenaService.listar().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(resenas,
                linkTo(methodOn(ResenaControllerV2.class).getAllResenas()).withSelfRel());
    }

    @GetMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Resena> getResenaById(@PathVariable Long id) {
        Resena resena = resenaService.buscarPorId(id);
        return assembler.toModel(resena);
    }

    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Resena>> createResena(
            @RequestBody ResenaRequest request,
            @RequestHeader("Authorization") String token) {

        Resena newResena = resenaService.crearResena(request, token);

        return ResponseEntity
                .created(linkTo(methodOn(ResenaControllerV2.class).getResenaById(newResena.getId())).toUri())
                .body(assembler.toModel(newResena));
    }

    @PutMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Resena>> updateResena(
            @PathVariable Long id,
            @RequestBody ResenaRequest request) {

        Resena updatedResena = resenaService.actualizarResena(id, request);

        return ResponseEntity
                .ok(assembler.toModel(updatedResena));
    }

    @DeleteMapping(value = "/{id}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<?> deleteResena(@PathVariable Long id) {
        resenaService.eliminarResena(id);
        return ResponseEntity.noContent().build();
    }
}
