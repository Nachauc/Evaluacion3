package com.usuarios.service;

import com.usuarios.model.Usuario;
import com.usuarios.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository =  usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public Optional<Usuario> autenticar(String correo, String passwordPlano) {
        return usuarioRepository.findByCorreo(correo).filter(usuario -> passwordEncoder.matches(passwordPlano, usuario.getPassword()));
    }
}
