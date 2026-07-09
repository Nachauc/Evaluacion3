package com.usuarios.controller;

import com.usuarios.dto.UsuarioRequest;
import com.usuarios.model.Usuario;
import com.usuarios.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@Tag(name = "Usuarios", description = "Operacions relacionadas con los Usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    @Operation(summary = "Listar todos los usuarios", description = "Registra todos los usuarios de la base de datos en una lista")
    public ResponseEntity<List<Usuario>> listar() {
        List<Usuario> usuarios = usuarioService.listarTodos();
        if (usuarios.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(usuarios);

    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar usuario", description = "Busca si el usuario se encuentre registrado mediante su ID")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id){
        Usuario usuario = usuarioService.buscarPorId(id);
        return ResponseEntity.ok(usuario);

    }

    @PostMapping
    @Operation(summary = "Crear un usuario",description = "Crea y registra un nuevo usuario a la base de datos")
    public ResponseEntity<Usuario> guardar(@Valid @RequestBody UsuarioRequest request){
        Usuario usuarioGuardado = usuarioService.crearDesdeRequest(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioGuardado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un usuario", description = "Busca un usuario en la base de datos y busca editar su informacion")
    public ResponseEntity<Usuario> actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest request) {
        Usuario usuarioActualizado = usuarioService.actualizar(id, request);
        return ResponseEntity.ok(usuarioActualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario", description = "Busca un usuario registrado en la base de datos y i este existe procede a eliminarlo")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/error")
    public ResponseEntity<Void> simularError() {
        usuarioService.simularError();
        return ResponseEntity.ok().build();
    }
}
