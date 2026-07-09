package com.wishlist.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class WishlistNoEncontradaException extends RuntimeException {

    public WishlistNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}