package com.usuarios.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre") private String nombre;
    @Column(name = "correo") private String correo;
    @Column(name = "password") private String password;
    @Column(name = "tipoDeUsuario") private String tipoDeUsuario;
}
