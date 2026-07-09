package com.resena.resena.service;

import com.resena.resena.dto.ResenaRequest;
import com.resena.resena.exception.ResenaNoEncontradaException;
import com.resena.resena.model.Resena;
import com.resena.resena.repository.ResenaRepository;
import com.resena.resena.webclient.ProductoClient;
import com.resena.resena.webclient.UsuarioClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ResenaService {
    private static final Logger log =
            LoggerFactory.getLogger(ResenaService.class);

    @Autowired
    private ResenaRepository repository;

    @Autowired
    private UsuarioClient usuarioClient;

    @Autowired
    private ProductoClient productoClient;

    public List<Resena> listar() {
        return repository.findAll();
    }

    public Resena buscarPorId(Long id) {
        log.info("Buscando pedido por id: {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new ResenaNoEncontradaException("No se encontro al usuario con id" + id));
    }

    public Resena crearResena(ResenaRequest request, String token) {
        log.info("Creando una reseña");

        Map<String, Object> usuario = usuarioClient.obtenerUsuarioId(request.getIdUsuario(),token);
        Map<String, Object> producto = productoClient.obtenerProductoId(request.getIdProducto());

        if (usuario == null || usuario.isEmpty()) {
            throw new RuntimeException("No se puede crear la reseña: El usuario no existe.");
        }

        if (producto == null || producto.isEmpty()) {
            throw new RuntimeException("No se puede crear la reseña: El producto no existe");
        }

        Resena resena = new Resena();
        resena.setIdProducto(request.getIdProducto());
        resena.setIdUsuario(request.getIdUsuario());
        resena.setEstrellas(request.getEstrellas());
        resena.setComentario(request.getComentario());

        return repository.save(resena);
    }

    public Resena actualizarResena(Long id, ResenaRequest request) {

        Resena resenaExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro al usuario con id: " + id));

        resenaExistente.setEstrellas(request.getEstrellas());
        resenaExistente.setComentario(request.getComentario());

        return repository.save(resenaExistente);
    }

    public void eliminarResena(Long id) {
        log.info("Eliminando la reseña con id: {}", id);

        Resena resena = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro al usuario con id: " + id));

        repository.delete(resena);
    }
}
