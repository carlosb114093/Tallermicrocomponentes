package com.alquiler.operaciones.service;

import com.alquiler.operaciones.client.VehiculosClient;
import com.alquiler.operaciones.dto.CambioEstadoDTO;
import com.alquiler.operaciones.dto.CrearSolicitudDTO;
import com.alquiler.operaciones.dto.SolicitudDTO;
import com.alquiler.operaciones.dto.VehiculoDTO;
import com.alquiler.operaciones.exception.SolicitudNotFoundException;
import com.alquiler.operaciones.exception.VehiculoNoDisponibleException;
import com.alquiler.operaciones.model.EstadoSolicitud;
import com.alquiler.operaciones.model.SolicitudAlquiler;
import com.alquiler.operaciones.repository.SolicitudRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class SolicitudService {

    private final SolicitudRepository repo;
    private final VehiculosClient vehiculosClient;

    public SolicitudService(SolicitudRepository repo, VehiculosClient vehiculosClient) {
        this.repo = repo;
        this.vehiculosClient = vehiculosClient;
    }

    public List<SolicitudDTO> listar() {
        List<SolicitudAlquiler> todas = repo.findAll();
        List<SolicitudDTO> resultado = new ArrayList<>();
        for (SolicitudAlquiler s : todas) {
            resultado.add(SolicitudDTO.fromEntity(s));
        }
        return resultado;
    }

    public SolicitudDTO obtener(Long id) {
        return SolicitudDTO.fromEntity(buscar(id));
    }

    public SolicitudDTO crear(CrearSolicitudDTO dto) {
        if (dto.getFechaFin().isBefore(dto.getFechaInicio())) {
            throw new IllegalArgumentException("fechaFin no puede ser anterior a fechaInicio");
        }

        VehiculoDTO vehiculo = vehiculosClient.getVehiculo(dto.getVehiculoId());
        if (vehiculo.getDisponible() == null || !vehiculo.getDisponible()) {
            throw new VehiculoNoDisponibleException(dto.getVehiculoId());
        }

        long dias = ChronoUnit.DAYS.between(dto.getFechaInicio(), dto.getFechaFin());
        if (dias == 0) dias = 1;
        BigDecimal precioTotal = vehiculo.getPrecioDia().multiply(BigDecimal.valueOf(dias));

        SolicitudAlquiler solicitud = new SolicitudAlquiler();
        solicitud.setVehiculoId(dto.getVehiculoId());
        solicitud.setClienteId(dto.getClienteId());
        solicitud.setFechaInicio(dto.getFechaInicio());
        solicitud.setFechaFin(dto.getFechaFin());
        solicitud.setEstado(EstadoSolicitud.ACTIVA);
        solicitud.setPrecioTotal(precioTotal);
        SolicitudAlquiler guardada = repo.save(solicitud);

        // marcar el vehiculo como no disponible
        vehiculosClient.cambiarEstado(dto.getVehiculoId(), new CambioEstadoDTO(false));

        return SolicitudDTO.fromEntity(guardada);
    }

    public SolicitudDTO cancelar(Long id) {
        SolicitudAlquiler solicitud = buscar(id);
        if (solicitud.getEstado() != EstadoSolicitud.ACTIVA) {
            throw new IllegalArgumentException("Solo se pueden cancelar solicitudes ACTIVA");
        }
        solicitud.setEstado(EstadoSolicitud.CANCELADA);
        SolicitudAlquiler guardada = repo.save(solicitud);

        // liberar el vehiculo
        vehiculosClient.cambiarEstado(solicitud.getVehiculoId(), new CambioEstadoDTO(true));

        return SolicitudDTO.fromEntity(guardada);
    }

    private SolicitudAlquiler buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new SolicitudNotFoundException(id));
    }
}
