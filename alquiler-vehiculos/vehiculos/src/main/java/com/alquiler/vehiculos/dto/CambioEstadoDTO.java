package com.alquiler.vehiculos.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CambioEstadoDTO {

    @NotNull
    private Boolean disponible;
}
