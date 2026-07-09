package Pagos.pagos.controller;

import Pagos.pagos.assemblers.PagoModelAssembler;
import Pagos.pagos.dto.PagoRequest;
import Pagos.pagos.model.Pago;
import Pagos.pagos.service.PagoService;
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
@RequestMapping("/api/v2/pagos")
public class PagoControllerV2 {

    @Autowired
    private PagoService pagoService;

    @Autowired
    private PagoModelAssembler assembler;

    @GetMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public CollectionModel<EntityModel<Pago>> getAllPagos() {
        List<EntityModel<Pago>> pagos = pagoService.listarTodos().stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        return CollectionModel.of(pagos,
                linkTo(methodOn(PagoControllerV2.class).getAllPagos()).withSelfRel());
    }

    @GetMapping(value = "/{codigo}", produces = MediaTypes.HAL_JSON_VALUE)
    public EntityModel<Pago> getPagoByCodigo(@PathVariable Long codigo) {
        Pago pago = pagoService.obtenerPorId(codigo);
        return assembler.toModel(pago);
    }

    @PostMapping(produces = MediaTypes.HAL_JSON_VALUE)
    public ResponseEntity<EntityModel<Pago>> addPago(@Valid @RequestBody PagoRequest request) {
        Pago newPago = pagoService.procesarPago(request);
        return ResponseEntity
                .created(linkTo(methodOn(PagoControllerV2.class).getPagoByCodigo(newPago.getId())).toUri())
                .body(assembler.toModel(newPago));
    }
}
