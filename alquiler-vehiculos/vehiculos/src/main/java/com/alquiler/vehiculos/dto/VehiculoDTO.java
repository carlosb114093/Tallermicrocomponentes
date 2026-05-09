package com.alquiler.vehiculos.dto;

import com.alquiler.vehiculos.model.TipoVehiculo;
import com.alquiler.vehiculos.model.Vehiculo;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehiculoDTO {

    private Long id;

    @NotBlank
    private String marca;

    @NotBlank
    private String modelo;

    @NotBlank
    private String matricula;

    @NotNull
    private TipoVehiculo tipo;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal precioDia;

    private Boolean disponible;

    public static VehiculoDTO fromEntity(Vehiculo v) {
        VehiculoDTO dto = new VehiculoDTO();
        dto.setId(v.getId());
        dto.setMarca(v.getMarca());
        dto.setModelo(v.getModelo());
        dto.setMatricula(v.getMatricula());
        dto.setTipo(v.getTipo());
        dto.setPrecioDia(v.getPrecioDia());
        dto.setDisponible(v.isDisponible());
        return dto;
    }

    public Vehiculo toEntity() {
        Vehiculo v = new Vehiculo();
        v.setId(this.id);
        v.setMarca(this.marca);
        v.setModelo(this.modelo);
        v.setMatricula(this.matricula);
        v.setTipo(this.tipo);
        v.setPrecioDia(this.precioDia);
        v.setDisponible(this.disponible == null || this.disponible);
        return v;
    }
}
