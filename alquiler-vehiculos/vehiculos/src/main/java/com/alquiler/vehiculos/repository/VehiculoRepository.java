package com.alquiler.vehiculos.repository;

import com.alquiler.vehiculos.model.TipoVehiculo;
import com.alquiler.vehiculos.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    List<Vehiculo> findByDisponibleTrue();

    List<Vehiculo> findByMarcaIgnoreCase(String marca);

    List<Vehiculo> findByTipo(TipoVehiculo tipo);

    List<Vehiculo> findByMarcaIgnoreCaseAndTipo(String marca, TipoVehiculo tipo);

    boolean existsByMatricula(String matricula);
}
