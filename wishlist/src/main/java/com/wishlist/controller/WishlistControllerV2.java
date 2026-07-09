package com.wishlist.controller;

import com.wishlist.assemblers.WishlistModelAssembler;
import com.wishlist.dto.WishlistRequest;
import com.wishlist.model.Wishlist;
import com.wishlist.service.WishlistService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api/v2/wishlists")
public class WishlistControllerV2 {

    private static final Logger log = LoggerFactory.getLogger(WishlistController.class);

    @Autowired
    private WishlistService wishlistService;

    @Autowired
    private WishlistModelAssembler assembler;

    @PostMapping("/usuario/{usuarioId}")
    public ResponseEntity<String> crearWishlist(@PathVariable Long usuarioId) {
        log.info("Petición HTTP: Crear/Verificar wishlist para usuario ID: {}", usuarioId);
        wishlistService.crearWishlist(usuarioId);
        return new ResponseEntity<>("Wishlist inicializada con éxito para el usuario " + usuarioId, HttpStatus.CREATED);
    }

    @DeleteMapping("/usuario/{usuarioId}")
    public ResponseEntity<String> eliminarWishlist(@PathVariable Long usuarioId) {
        log.info("Petición HTTP: Eliminar wishlist completa para usuario ID: {}", usuarioId);
        wishlistService.eliminarWishlist(usuarioId);
        return new ResponseEntity<>("Wishlist eliminada por completo para el usuario " + usuarioId, HttpStatus.OK);
    }

    @PostMapping("/usuario/{usuarioId}/producto/{productoId}")
    public ResponseEntity<WishlistRequest> agregarProducto(
            @PathVariable Long usuarioId,
            @PathVariable Long productoId) {
        log.info("Petición HTTP: Agregar producto ID: {} a la wishlist del usuario ID: {}", productoId, usuarioId);

        Wishlist nuevoItem = wishlistService.agregarProducto(usuarioId, productoId);

        WishlistRequest dto = assembler.toModel(nuevoItem);

        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @DeleteMapping("/usuario/{usuarioId}/producto/{productoId}")
    public ResponseEntity<String> eliminarProductoDeWishlist(
            @PathVariable Long usuarioId,
            @PathVariable Long productoId) {
        log.info("Petición HTTP: Quitar producto ID: {} de la wishlist del usuario ID: {}", productoId, usuarioId);
        wishlistService.eliminarProductoDeWishlist(usuarioId, productoId);
        return new ResponseEntity<>("Producto quitado de la wishlist con éxito", HttpStatus.OK);
    }

    @PostMapping("/usuario/{usuarioId}/pasar-a-pedido")
    public ResponseEntity<CollectionModel<WishlistRequest>> pasarWishlistAPedido(@PathVariable Long usuarioId) {
        log.info("Petición HTTP: Procesar wishlist del usuario ID: {} para convertir a pedido", usuarioId);

        List<Wishlist> items = wishlistService.pasarWishlistAPedido(usuarioId);

        List<WishlistRequest> dtos = items.stream()
                .map(assembler::toModel)
                .collect(Collectors.toList());

        CollectionModel<WishlistRequest> model = CollectionModel.of(dtos,
                linkTo(methodOn(WishlistController.class).pasarWishlistAPedido(usuarioId)).withSelfRel());

        return new ResponseEntity<>(model, HttpStatus.OK);
    }
}