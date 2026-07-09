package com.wishlist.assemblers;

import com.wishlist.controller.WishlistController;
import com.wishlist.dto.WishlistRequest;
import com.wishlist.model.Wishlist;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@Component
public class WishlistModelAssembler implements RepresentationModelAssembler<Wishlist, WishlistRequest> {

    @Override
    public WishlistRequest toModel(Wishlist entity) {
        WishlistRequest dto = new WishlistRequest(
                entity.getId(),
                entity.getUsuarioId(),
                entity.getProductoId(),
                entity.getNombreProducto()
        );

        dto.add(linkTo(methodOn(WishlistController.class)
                .eliminarProductoDeWishlist(entity.getUsuarioId(), entity.getProductoId()))
                .withSelfRel());

        dto.add(linkTo(methodOn(WishlistController.class)
                .eliminarWishlist(entity.getUsuarioId()))
                .withRel("eliminar_wishlist_completa"));

        dto.add(linkTo(methodOn(WishlistController.class)
                .pasarWishlistAPedido(entity.getUsuarioId()))
                .withRel("pasar_a_pedido"));

        return dto;
    }
}