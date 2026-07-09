package com.resena.resena.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ResenaRequest {

    @NotNull(message =  "El ID del producto es obligatorio")
    private Long idProducto;

    @NotNull(message = "El ID del usuario es obligatorio")
    private Long idUsuario;

    @NotNull(message = "La calificación en estrellas es obligatoria")
    @Min(value = 1, message = "la calificacion minima es de 1 estrella")
    @Max(value = 5, message = "La calificacion maxima es de 5 estrellas")
    private Integer estrellas;

    @NotBlank(message = "El comentario no puede estar vacio")
    private String comentario;

    public ResenaRequest() {
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Integer getEstrellas() {
        return estrellas;
    }

    public void setEstrellas(Integer estrellas) {
        this.estrellas = estrellas;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}
