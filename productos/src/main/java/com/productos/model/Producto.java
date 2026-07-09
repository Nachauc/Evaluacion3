package com.productos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre") private String nombre;
    @Column(name = "precio") private Integer precio;
    @Column(name = "descripcion") private String descripcion;
    @Column(name = "categoria") private String categoria;
}
