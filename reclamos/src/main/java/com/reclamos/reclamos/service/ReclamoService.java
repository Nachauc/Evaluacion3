package com.reclamos.reclamos.service;


import com.reclamos.reclamos.dto.ReclamoRequest;
import com.reclamos.reclamos.model.Reclamos;
import com.reclamos.reclamos.repository.ReclamosRepository;
import com.reclamos.reclamos.webclient.PedidoClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReclamoService {

    @Autowired
    private ReclamosRepository reclamosRepository;

    @Autowired
    private PedidoClient pedidoClient;

    private static final Logger log =
            LoggerFactory.getLogger(ReclamoService.class);

    public List<Reclamos> listarReclamos(){
        return reclamosRepository.findAll();
    }

    public Reclamos buscarReclamoPorId(Long id){
        log.info("Buscando reclamo con ID: {}", id);

        return reclamosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamo no encontrado con la ID: {}"+ id));
    }

    public Reclamos agregarReclamo(ReclamoRequest request) {
        log.info("Agregando reclamo para el pedido: {}", request.getPedidoId());

        Map<String, Object> pedido = pedidoClient.obtenerPedidoPorId(request.getPedidoId());
        log.info("Pedido encontrado: {}", pedido);

        if (pedido == null || pedido.isEmpty()) {
            throw new RuntimeException(
                    "No se puede crear el reclamo: el pedido con id " + request.getPedidoId() + " no existe");
        }

        Reclamos nuevoReclamo = new Reclamos();
        nuevoReclamo.setNombreUsuario(request.getNombreUsuario());
        nuevoReclamo.setDescripcionReclamo(request.getDescripcionReclamo());
        nuevoReclamo.setPedidoId(request.getPedidoId());
        nuevoReclamo.setFechaReclamo(new java.util.Date());

        return reclamosRepository.save(nuevoReclamo);

    }

    public Reclamos actualizarReclamo(Long id, ReclamoRequest request) {
        log.info("Actualizando reclamo: {}", request);
        Reclamos reclamoVigente = reclamosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No hay un reclamo registrado con el ID"+ id ));

        reclamoVigente.setNombreUsuario(request.getNombreUsuario());
        reclamoVigente.setDescripcionReclamo(request.getDescripcionReclamo());
        reclamoVigente.setFechaReclamo( new java.util.Date());

        return reclamosRepository.save(reclamoVigente);

    }

    public void eliminarReclamo(Long id) {
        log.info("Eliminando reclamo: {}", id);
        Reclamos reclamoVigente = reclamosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("No hay un reclamo registrado con el ID"+ id ));

        reclamosRepository.delete(reclamoVigente);

    }



}
