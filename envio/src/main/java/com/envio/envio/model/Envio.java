package com.envio.envio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Envio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "idPedido") private Long idPedido;
    @Column(name = "idUsuario") private Long idUsuario;
    @Column(name = "fecha", nullable = false, updatable = false) private Date fecha;
    @Column(name = "direccion")private String direccion;
    @Column(name = "estado")private String estado;

    @PrePersist
    protected void onCreate() {
        this.fecha = new Date();
    }
}
