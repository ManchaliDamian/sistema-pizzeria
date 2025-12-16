package com.pizzeria.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PizzaDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private String urlFoto;
    private Boolean disponible;
}
