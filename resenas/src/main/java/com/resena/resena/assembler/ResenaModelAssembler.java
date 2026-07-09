package com.resena.resena.assembler;

import com.resena.resena.controller.ResenaControllerV2;
import com.resena.resena.model.Resena;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
@Component
public class ResenaModelAssembler implements RepresentationModelAssembler<Resena, EntityModel<Resena>> {

    @Override
    public EntityModel<Resena> toModel(Resena resena) {
        return EntityModel.of(resena,
                linkTo(methodOn(ResenaControllerV2.class).getResenaById(resena.getId())).withSelfRel(),
                linkTo(methodOn(ResenaControllerV2.class).getAllResenas()).withRel("resenas"));
    }
}
