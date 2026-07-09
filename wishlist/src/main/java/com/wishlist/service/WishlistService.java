package com.wishlist.service;

import com.wishlist.model.Wishlist;
import com.wishlist.repository.WishlistRepository;
import com.wishlist.webclient.ProductoClient;
import com.wishlist.webclient.UsuarioClient;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@Transactional
public class WishlistService {

    private static final Logger log = LoggerFactory.getLogger(WishlistService.class);

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    @Autowired
    private ProductoClient productoClient;

    public void crearWishlist(Long usuarioId) {
        log.info("Inicializando/Verificando wishlist para el usuario: {}", usuarioId);
        validarUsuario(usuarioId);
    }

    public void eliminarWishlist(Long usuarioId) {
        log.info("Eliminando por completo la wishlist del usuario: {}", usuarioId);
        wishlistRepository.deleteByUsuarioId(usuarioId);
    }

    public Wishlist agregarProducto(Long usuarioId, Long productoId) {
        log.info("Agregando producto {} a la wishlist del usuario {}", productoId, usuarioId);

        validarUsuario(usuarioId);
        Map<String, Object> producto = validarProducto(productoId);

        if (wishlistRepository.existsByUsuarioIdAndProductoId(usuarioId, productoId)) {
            throw new RuntimeException("El producto ya se encuentra en la wishlist");
        }

        Wishlist item = new Wishlist();
        item.setUsuarioId(usuarioId);
        item.setProductoId(productoId);
        item.setNombreProducto((String) producto.get("nombre"));

        return wishlistRepository.save(item);
    }

    public void eliminarProductoDeWishlist(Long usuarioId, Long productoId) {
        log.info("Quitando producto {} de la wishlist del usuario {}", productoId, usuarioId);
        wishlistRepository.deleteByUsuarioIdAndProductoId(usuarioId, productoId);
    }

    public List<Wishlist> pasarWishlistAPedido(Long usuarioId) {
        log.info("Preparando productos de la wishlist del usuario {} para convertirlos en pedido", usuarioId);

        List<Wishlist> productosWishlist = wishlistRepository.findByUsuarioId(usuarioId);

        if (productosWishlist.isEmpty()) {
            throw new RuntimeException("La wishlist está vacía, no hay productos para procesar");
        }

        wishlistRepository.deleteByUsuarioId(usuarioId);

        return productosWishlist;
    }

    private void validarUsuario(Long usuarioId) {
        Map<String, Object> usuario = usuarioClient.obtenerUsuarioId(usuarioId);
        if (usuario == null || usuario.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado, acción no permitida");
        }
    }

    private Map<String, Object> validarProducto(Long productoId) {
        Map<String, Object> producto = productoClient.obtenerProductoId(productoId);
        if (producto == null || producto.isEmpty()) {
            throw new RuntimeException("Producto no encontrado, acción no permitida");
        }
        return producto;
    }
}