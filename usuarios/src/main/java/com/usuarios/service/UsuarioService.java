package com.usuarios.service;

import com.usuarios.dto.UsuarioRequest;
import com.usuarios.exception.UsuarioNoEncontradoException;
import com.usuarios.model.Usuario;
import com.usuarios.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UsuarioService {
    private static final Logger log =
            LoggerFactory.getLogger(UsuarioService.class);

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Usuario> listarTodos() {
        log.info("Listando todos los usuarios");
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        log.info("Buscando usuario por id: {}", id);
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("No se encontro al usuario con id" + id));
    }

    public Usuario crearDesdeRequest(UsuarioRequest request){
        log.info("Iniciando proceso con el correo: {}", request.getCorreo());
        Usuario usuario  =  new Usuario();

        usuario.setNombre(request.getNombre());
        usuario.setCorreo(request.getCorreo());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setTipoDeUsuario(request.getTipoDeUsuario());
        return usuarioRepository.save(usuario);
    }

    public  Usuario actualizar(Long id, UsuarioRequest request){
        log.info("Actualizando usuario con id: {}", id);
        Usuario usuario = buscarPorId(id);
        usuario.setNombre(request.getNombre());
        usuario.setTipoDeUsuario(request.getTipoDeUsuario());
        usuario.setCorreo(request.getCorreo());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        return usuarioRepository.save(usuario);
    }

    public void eliminar(Long id) {
        log.info("Eliminando usuario con id: {}", id);
        Usuario usuario = buscarPorId(id);
        usuarioRepository.delete(usuario);
    }

    public void simularError() {
        log.error("Se ejecutó el método para simular un error interno");
        throw new RuntimeException("Error simulado para pruebas");
    }
}
