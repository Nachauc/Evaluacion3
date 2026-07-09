package com.wishlist.controller;

import com.wishlist.model.Wishlist;
import com.wishlist.service.WishlistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/wishlists")
@Tag(name = "wishlists",description = "Operaciones relacionadas con los wishlists.")
public class WishlistController {

    private static final Logger log = LoggerFactory.getLogger(WishlistController.class);

    @Autowired
    private WishlistService wishlistService;

    @PostMapping("/usuario/{usuarioId}")
    @Operation(summary = "Crear/Verificar wishlist usuario",description = "Crea la wishlist para el usuario por su ID")
    public ResponseEntity<String> crearWishlist(@PathVariable Long usuarioId) {
        log.info("Petición HTTP: Crear/Verificar wishlist para usuario ID: {}", usuarioId);
        wishlistService.crearWishlist(usuarioId);
        return new ResponseEntity<>("Wishlist inicializada con éxito para el usuario " + usuarioId, HttpStatus.CREATED);
    }

    @DeleteMapping("/usuario/{usuarioId}")
    @Operation(summary = "Elimina wishlist de usuario",description = "Elimina ls wishlist del usuario por su ID")
    public ResponseEntity<String> eliminarWishlist(@PathVariable Long usuarioId) {
        log.info("Petición HTTP: Eliminar wishlist completa para usuario ID: {}", usuarioId);
        wishlistService.eliminarWishlist(usuarioId);
        return new ResponseEntity<>("Wishlist eliminada por completo para el usuario " + usuarioId, HttpStatus.OK);
    }

    @PostMapping("/usuario/{usuarioId}/producto/{productoId}")
    @Operation(summary = "Agrega producto a la wishlist",description = "Agrega un producto a la wishlist para el usuario por su ID")
    public ResponseEntity<Wishlist> agregarProducto(
            @PathVariable Long usuarioId,
            @PathVariable Long productoId) {
        log.info("Petición HTTP: Agregar producto ID: {} a la wishlist del usuario ID: {}", productoId, usuarioId);
        Wishlist nuevoItem = wishlistService.agregarProducto(usuarioId, productoId);
        return new ResponseEntity<>(nuevoItem, HttpStatus.CREATED);
    }

    @DeleteMapping("/usuario/{usuarioId}/producto/{productoId}")
    @Operation(summary = "Quita producto a la wishlist",description = "Quita un producto a la wishlist para el usuario por su ID")
    public ResponseEntity<String> eliminarProductoDeWishlist(
            @PathVariable Long usuarioId,
            @PathVariable Long productoId) {
        log.info("Petición HTTP: Quitar producto ID: {} de la wishlist del usuario ID: {}", productoId, usuarioId);
        wishlistService.eliminarProductoDeWishlist(usuarioId, productoId);
        return new ResponseEntity<>("Producto quitado de la wishlist con éxito", HttpStatus.OK);
    }

    @PostMapping("/usuario/{usuarioId}/pasar-a-pedido")
    @Operation(summary = "Vuelve la wishlist a un pedido",description = "Confirma la wishlist para que pase a ser un pedido")
    public ResponseEntity<List<Wishlist>> pasarWishlistAPedido(@PathVariable Long usuarioId) {
        log.info("Petición HTTP: Procesar wishlist del usuario ID: {} para convertir a pedido", usuarioId);
        List<Wishlist> items = wishlistService.pasarWishlistAPedido(usuarioId);
        return new ResponseEntity<>(items, HttpStatus.OK);
    }
}