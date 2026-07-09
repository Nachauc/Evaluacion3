package com.reclamos.reclamos.exception;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private int codigoStatus;
    private Date timestamp;
    private String mensaje;
    private String descripcion;



}
