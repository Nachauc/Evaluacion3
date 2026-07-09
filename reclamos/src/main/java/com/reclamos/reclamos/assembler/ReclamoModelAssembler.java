package com.reclamos.reclamos.assembler;

import com.reclamos.reclamos.controller.ReclamosControllerV2;
import com.reclamos.reclamos.model.Reclamos;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class ReclamoModelAssembler implements RepresentationModelAssembler<Reclamos, EntityModel<Reclamos>> {

    @Override
    public EntityModel<Reclamos> toModel(Reclamos reclamos) {
        return EntityModel.of(reclamos,
                linkTo(methodOn(ReclamosControllerV2.class).getCarreraByCodigo(reclamos.getId())).withSelfRel(),
                linkTo(methodOn(ReclamosControllerV2.class).getAllCarreras()).withRel("reclamos"));
    }
}
