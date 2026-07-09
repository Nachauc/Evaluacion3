package com.pedidos.service;

import com.pedidos.dto.PedidoRequest;
import com.pedidos.exception.PedidoNoEncontradoException;
import com.pedidos.model.Pedido;
import com.pedidos.repository.PedidoRepository;
import com.pedidos.webclient.InventarioClient;
import com.pedidos.webclient.ProductoClient;
import com.pedidos.webclient.UsuarioClient;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class PedidoService {
    private static final Logger log =
            LoggerFactory.getLogger(PedidoService.class);

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    @Autowired
    private ProductoClient productoClient;

    @Autowired
    private InventarioClient inventarioClient;

    public List<Pedido> listarPedidos() {
        log.info("Listando todos los pedidos");
        return pedidoRepository.findAll();}

    public Pedido buscarPorId(Long id) {
        log.info("Buscando pedido por id: {}", id);
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new PedidoNoEncontradoException("No se encontro al usuario con id" + id));
    }

    public Pedido guardarPedido(PedidoRequest request){
        log.info("Guardando un nuevo pedido ");

        Map<String,Object> usuario = usuarioClient.obtenerUsuarioId(request.getUsuarioId());
        log.info("Usuario encontrado: {}", usuario);

        if(usuario == null || usuario.isEmpty()){
            throw new RuntimeException("Usuario no encontrado, no se puede crear pedido");
        }

        Map<String,Object> producto = productoClient.obtenerProductoId(request.getProductoId());
        log.info("Producto encontrado: {}", producto);

        if (producto == null || producto.isEmpty()) {
            throw new RuntimeException("Producto no encontrado, no se puede crear el pedido");
        }

        log.info("Solicitando el descuento del stock del producto: {}", request.getProductoId());
        inventarioClient.modificarStock(request.getProductoId(), -request.getCantidad());

        Pedido pedido = new Pedido();
        pedido.setUsuarioId(request.getUsuarioId());
        pedido.setProductoId(request.getProductoId());
        pedido.setCantidad(request.getCantidad());
        pedido.setNombreProducto((String) producto.get("nombre"));

        return pedidoRepository.save(pedido);
    }

    public void eliminar(Long id) {
        log.info("Eliminando pedido con id: {}", id);
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }

}
