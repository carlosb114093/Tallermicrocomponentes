package com.alquiler.operaciones.dto;

import com.alquiler.operaciones.model.EstadoSolicitud;
import com.alquiler.operaciones.model.SolicitudAlquiler;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudDTO {

    private Long id;
    private Long vehiculoId;
    private Long clienteId;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private EstadoSolicitud estado;
    private BigDecimal precioTotal;

    public static SolicitudDTO fromEntity(SolicitudAlquiler s) {
        SolicitudDTO dto = new SolicitudDTO();
        dto.setId(s.getId());
        dto.setVehiculoId(s.getVehiculoId());
        dto.setClienteId(s.getClienteId());
        dto.setFechaInicio(s.getFechaInicio());
        dto.setFechaFin(s.getFechaFin());
        dto.setEstado(s.getEstado());
        dto.setPrecioTotal(s.getPrecioTotal());
        return dto;
    }
}
