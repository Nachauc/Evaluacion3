package Pagos.pagos.service;

import Pagos.pagos.dto.PagoRequest;
import Pagos.pagos.exception.PedidoNoEncontradoException;
import Pagos.pagos.model.Pago;
import Pagos.pagos.repository.PagoRepository;
import Pagos.pagos.webclient.PedidoClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class PagoService {

    private static final Logger log = LoggerFactory.getLogger(PagoService.class);

    private final PagoRepository pagoRepository;
    private final PedidoClient pedidoClient;

    public PagoService(PagoRepository pagoRepository, PedidoClient pedidoClient) {
        this.pagoRepository = pagoRepository;
        this.pedidoClient = pedidoClient;
    }

    public Pago procesarPago(PagoRequest request){
        log.info("Procesando pago para el pedido: {}", request.getPedidoId());

        Map<String, Object> pedido = pedidoClient.obtenerPedidoPorId(request.getPedidoId());
        log.info("Pedido encontrado: {}", pedido);

        if (pedido == null || pedido.isEmpty()) {
            throw new PedidoNoEncontradoException(
                    "No se puede procesar el pago: el pedido con id " + request.getPedidoId() + " no existe");
        }

        Pago pago = new Pago();

        pago.setPedidoId(request.getPedidoId());
        pago.setMonto(request.getMonto());
        pago.setMetodoPago(request.getMetodoPago());
        pago.setFechaPago(LocalDateTime.now());
        pago.setEstado("Pago Realizado");

        return  pagoRepository.save(pago);
    }

    public List<Pago> listarTodos(){
        return pagoRepository.findAll();
    }

    public Pago obtenerPorId(Long id){
        return pagoRepository.findById(id).orElse(null);
    }
}

