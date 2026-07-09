package com.reclamos.reclamos.model;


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

public class Reclamos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombreUsuario")private String nombreUsuario;
    @Column(name = "fechaReclamo") private Date fechaReclamo;
    @Column(name = "descripcionReclamo") private String descripcionReclamo;
    @Column(name = "pedidoId", nullable = false) private Long pedidoId;


}
