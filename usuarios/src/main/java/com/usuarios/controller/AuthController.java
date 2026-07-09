package com.usuarios.controller;


import com.usuarios.dto.LoginRequest;
import com.usuarios.dto.LoginResponse;
import com.usuarios.model.Usuario;
import com.usuarios.security.JwtService;
import com.usuarios.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        Optional<Usuario> usuario = authService.autenticar(request.getCorreo(), request.getPassword());

        if (usuario.isEmpty()){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("mensaje", "Credenciales incorrectas"));
        }

        String token = jwtService.generarToken(usuario.get().getCorreo(), usuario.get().getTipoDeUsuario());
        return ResponseEntity.ok(new LoginResponse(token, "Bearer"));

    }
}
