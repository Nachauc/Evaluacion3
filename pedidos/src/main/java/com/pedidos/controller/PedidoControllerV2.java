package com.pedidos.controller;

import com.pedidos.assemblers.PedidoModelAssembler;
import com.pedidos.dto.PedidoRequest;
import com.pedidos.model.Pedido;
import com.pedidos.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.MediaTypes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.Media;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v2/pedidos")
public class PedidoControllerV2 {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private PedidoModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Pedido>> getAllPedidos() {
        List<EntityModel<Pedido>> pedidos = pedidoService.listarPedidos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(pedidos,
                linkTo(methodOn(PedidoControllerV2.class).getAllPedidos()).withSelfRel());
    }

    @GetMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Pedido> getPedidoByCodigo(@PathVariable Long codigo) {
        Pedido pedido = pedidoService.buscarPorId(codigo);
        return assembler.toModel(pedido);
    }

    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Pedido>> crearPedido(@Valid @RequestBody PedidoRequest request) {
        Pedido newPedido = pedidoService.guardarPedido(request);
        return ResponseEntity
                .created(linkTo(methodOn(PedidoControllerV2.class).getPedidoByCodigo(newPedido.getId())).toUri())
                .body(assembler.toModel(newPedido));
    }

    @DeleteMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<?> eliminarPedido(@PathVariable Long codigo) {
        pedidoService.eliminar(codigo);
        return ResponseEntity.noContent().build();
    }
}
