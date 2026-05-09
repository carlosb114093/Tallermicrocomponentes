package com.alquiler.operaciones.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehiculoDTO {

    private Long id;
    private String marca;
    private String modelo;
    private String matricula;
    private String tipo;
    private BigDecimal precioDia;
    private Boolean disponible;
}
