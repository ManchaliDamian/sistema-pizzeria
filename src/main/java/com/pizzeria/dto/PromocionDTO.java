package com.pizzeria.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromocionDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double descuentoPorcentaje;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Boolean activa;
    private String urlFoto;
}

