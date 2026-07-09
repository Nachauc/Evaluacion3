package Pagos.pagos.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public class PagoRequest {

    @NotNull(message ="El Id del pedido es obligatorio")
    private Long pedidoId;

    @NotNull(message ="El monto es obligatorio")
    @Positive(message ="El monto debe ser mayor a cero")
    private Double monto;

    @NotNull(message ="El metodo de pago es obligatorio")
    private String metodoPago;

    public PagoRequest() {}
    public Long getPedidoId() {return pedidoId;}
    public void setPedidoId(Long pedidoId) {this.pedidoId = pedidoId;}
    public Double getMonto() {return monto;}
    public void setMonto(Double monto) {this.monto = monto;}
    public String getMetodoPago() {return metodoPago;}
    public void setMetodoPago(String metodoPago) {this.metodoPago = metodoPago;}

}
