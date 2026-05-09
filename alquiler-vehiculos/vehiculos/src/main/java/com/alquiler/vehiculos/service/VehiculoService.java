package com.alquiler.vehiculos.service;

import com.alquiler.vehiculos.dto.VehiculoDTO;
import com.alquiler.vehiculos.exception.MatriculaDuplicadaException;
import com.alquiler.vehiculos.exception.VehiculoNotFoundException;
import com.alquiler.vehiculos.model.TipoVehiculo;
import com.alquiler.vehiculos.model.Vehiculo;
import com.alquiler.vehiculos.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class VehiculoService {

    private final VehiculoRepository repo;

    public VehiculoService(VehiculoRepository repo) {
        this.repo = repo;
    }

    public List<VehiculoDTO> listar() {
        List<Vehiculo> entidades = repo.findAll();
        List<VehiculoDTO> resultado = new ArrayList<>();
        for (Vehiculo v : entidades) {
            resultado.add(VehiculoDTO.fromEntity(v));
        }
        return resultado;
    }

    public VehiculoDTO obtener(Long id) {
        return VehiculoDTO.fromEntity(buscar(id));
    }

    public List<VehiculoDTO> disponibles() {
        return repo.findByDisponibleTrue().stream()
                .map(VehiculoDTO::fromEntity)
                .toList();
    }

    public List<VehiculoDTO> buscar(String marca, TipoVehiculo tipo) {
        List<Vehiculo> resultado;
        if (marca != null && tipo != null) {
            resultado = repo.findByMarcaIgnoreCaseAndTipo(marca, tipo);
        } else if (marca != null) {
            resultado = repo.findByMarcaIgnoreCase(marca);
        } else if (tipo != null) {
            resultado = repo.findByTipo(tipo);
        } else {
            resultado = repo.findAll();
        }
        return resultado.stream().map(VehiculoDTO::fromEntity).toList();
    }

    public VehiculoDTO crear(VehiculoDTO dto) {
        if (repo.existsByMatricula(dto.getMatricula())) {
            throw new MatriculaDuplicadaException(dto.getMatricula());
        }
        Vehiculo guardado = repo.save(dto.toEntity());
        return VehiculoDTO.fromEntity(guardado);
    }

    public VehiculoDTO actualizar(Long id, VehiculoDTO dto) {
        Vehiculo existente = buscar(id);
        if (!existente.getMatricula().equals(dto.getMatricula())
                && repo.existsByMatricula(dto.getMatricula())) {
            throw new MatriculaDuplicadaException(dto.getMatricula());
        }
        existente.setMarca(dto.getMarca());
        existente.setModelo(dto.getModelo());
        existente.setMatricula(dto.getMatricula());
        existente.setTipo(dto.getTipo());
        existente.setPrecioDia(dto.getPrecioDia());
        if (dto.getDisponible() != null) {
            existente.setDisponible(dto.getDisponible());
        }
        return VehiculoDTO.fromEntity(repo.save(existente));
    }

    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new VehiculoNotFoundException(id);
        }
        repo.deleteById(id);
    }

    public VehiculoDTO cambiarEstado(Long id, boolean disponible) {
        Vehiculo v = buscar(id);
        v.setDisponible(disponible);
        return VehiculoDTO.fromEntity(repo.save(v));
    }

    private Vehiculo buscar(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new VehiculoNotFoundException(id));
    }
}
