package com.envio.envio.controller;

import com.envio.envio.assemblers.EnvioModelAssembler;
import com.envio.envio.dto.EnvioRequest;
import com.envio.envio.model.Envio;
import com.envio.envio.service.EnvioService;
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
@RequestMapping("/api/v2/envios")
public class EnvioControllerV2 {

    @Autowired
    private EnvioService envioService;

    @Autowired
    private EnvioModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Envio>> getAllEnvios() {
        List<EntityModel<Envio>> envios = envioService.listar().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(envios,
                linkTo(methodOn(EnvioControllerV2.class).getAllEnvios()).withSelfRel());
    }

    @GetMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Envio> getEnvioByCodigo(@PathVariable Long codigo) {
        Envio envio = envioService.buscarPorId(codigo);
        return assembler.toModel(envio);
    }

    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Envio>> crearEnvio(@Valid @RequestBody EnvioRequest request) {
        Envio newEnvio = envioService.guardar(request);
        return  ResponseEntity
                .created(linkTo(methodOn(EnvioControllerV2.class).getEnvioByCodigo(newEnvio.getId())).toUri())
                .body(assembler.toModel(newEnvio));
    }

    @PutMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Envio>> updateEnvio(@PathVariable Long codigo,@Valid @RequestBody EnvioRequest request) {
    Envio envioActualizado  = envioService.actualizar(codigo, request);
    return ResponseEntity
            .ok(assembler.toModel(envioActualizado));
    }

    @DeleteMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<?> deleteEnvio(@PathVariable Long codigo) {
        envioService.eliminar(codigo);
        return ResponseEntity.noContent().build();
    }


}
