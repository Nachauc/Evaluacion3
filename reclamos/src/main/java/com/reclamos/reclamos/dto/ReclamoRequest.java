package com.reclamos.reclamos.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ReclamoRequest {

    @NotBlank(message = "El nombre del usuario es obligatorio")
    @Size(min = 1, max = 100,message = "El nombre del usuario debe tener entre 1 y 100 caracteres ")
    private String nombreUsuario;

    @NotBlank(message = "La descripcion del reclamo es obligatoria")
    @Size(min = 10, max = 500, message = "La descripcion debe tener entre 10 y 500 caracteres")
    private String descripcionReclamo;

    @NotNull(message = "El id del pedido es obligatorio")
    private Long pedidoId;

    public ReclamoRequest() {
    }

    public ReclamoRequest(String nombreUsuario, String descripcionReclamo, Long pedidoId) {
        this.nombreUsuario = nombreUsuario;
        this.descripcionReclamo = descripcionReclamo;
        this.pedidoId = pedidoId;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getDescripcionReclamo() {
        return descripcionReclamo;
    }

    public void setDescripcionReclamo(String descripcionReclamo) {
        this.descripcionReclamo = descripcionReclamo;
    }

    public Long getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(Long pedidoId) {
        this.pedidoId = pedidoId;
    }
}
