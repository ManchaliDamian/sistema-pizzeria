package com.pizzeria.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private String mensaje;
    private Integer codigoEstado;
    private Long timestamp;

    public ErrorResponse(String mensaje, Integer codigoEstado) {
        this.mensaje = mensaje;
        this.codigoEstado = codigoEstado;
        this.timestamp = System.currentTimeMillis();
    }
}

