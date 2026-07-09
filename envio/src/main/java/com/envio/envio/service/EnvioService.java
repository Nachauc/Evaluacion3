package com.envio.envio.service;

import com.envio.envio.dto.EnvioRequest;
import com.envio.envio.model.Envio;
import com.envio.envio.exception.EnvioNoEncontradoException;
import com.envio.envio.webClient.PedidoClient;
import com.envio.envio.webClient.UsuarioClient;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.envio.envio.repository.EnvioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


import java.util.List;
import java.util.Map;

@Service
public class EnvioService {
    private static final Logger log =
            LoggerFactory.getLogger(EnvioService.class);
    @Autowired
    private EnvioRepository repository;
    @Autowired
    private UsuarioClient usuarioClient;
    @Autowired
    private PedidoClient pedidoClient;

    public List<Envio> listar() {
        return repository.findAll();
    }

    public Envio guardar(EnvioRequest request) {
        log.info("Iniciando guardar");

        String tokenHeader = null;
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes != null) {
            HttpServletRequest contextRequest = attributes.getRequest();
            tokenHeader = contextRequest.getHeader("Authorization");
        }

        if (tokenHeader == null || tokenHeader.isEmpty()) {
            throw new RuntimeException("Acceso denegado: No se proporcionó un token de autorización");
        }

        Map<String,Object> usuario = usuarioClient.obtenerUsuarioId(request.getIdUsuario(), tokenHeader);
        Map<String,Object> pedido = pedidoClient.obtenerPedidoId(request.getIdPedido(), tokenHeader);

        if(usuario == null || usuario.isEmpty()){
            throw new RuntimeException("Usuario no encontrado, no se puede crear el envio");
        }

        if (pedido == null || pedido.isEmpty()) {
            throw new RuntimeException("Pedido no encontrado, no se puede crear el envio");
        }


        Envio envio = new Envio();
        envio.setIdPedido(request.getIdPedido());
        envio.setIdUsuario(request.getIdUsuario());
        envio.setDireccion(request.getDireccion());
        envio.setEstado(request.getEstado());
        return repository.save(envio);
    }


    public Envio buscarPorId(Long id) {
        log.info("Buscando envio con id: {}", id);
        return repository.findById(id).orElseThrow(() -> new EnvioNoEncontradoException("No se encontró el envio con id: " + id));
    }

    public  Envio actualizar(Long id, EnvioRequest request){
        log.info("Actualizando envio con id: {}", id);

        String tokenHeader = null;
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attributes != null) {
            tokenHeader = attributes.getRequest().getHeader("Authorization");
        }

        if (tokenHeader == null || tokenHeader.isEmpty()) {
            throw new RuntimeException("Acceso denegado: No se proporcionó un token de autorización");
        }

        Envio envio = buscarPorId(id);
        envio.setDireccion(request.getDireccion());
        envio.setEstado(request.getEstado());
        return repository.save(envio);
    }

    public void eliminar(Long id) {
        log.info("Eliminando envio con id: {}", id);
        Envio envio = buscarPorId(id);
        repository.delete(envio);
    }
}