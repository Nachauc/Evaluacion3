    package com.pedidos.dto;


    import jakarta.validation.constraints.Min;
    import jakarta.validation.constraints.NotNull;

    public class PedidoRequest {

        @NotNull(message = "El ID de usuario es obligatorio")
        private Long usuarioId;

        @NotNull(message = "El ID de producto es obligatorio")
        private Long productoId;

        @NotNull(message = "La cantidad es obligatoria")
        @Min(value = 1, message = "La cantidad debe ser a lo menos de 1")
        private Integer cantidad;

        public PedidoRequest() {
        }

        public Long getUsuarioId() { return usuarioId; }
        public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
        public Long getProductoId() { return productoId; }
        public void setProductoId(Long productoId) { this.productoId = productoId; }
        public  Integer getCantidad() { return cantidad; }
        public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    }
