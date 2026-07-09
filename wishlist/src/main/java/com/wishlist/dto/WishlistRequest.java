package com.wishlist.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.hateoas.RepresentationModel;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class WishlistRequest extends RepresentationModel<WishlistRequest> {
    private Long id;
    private Long usuarioId;
    private Long productoId;
    private String nombreProducto;
}