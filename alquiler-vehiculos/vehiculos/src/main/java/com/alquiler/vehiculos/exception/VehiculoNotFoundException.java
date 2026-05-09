package com.alquiler.vehiculos.exception;

public class VehiculoNotFoundException extends RuntimeException {
    public VehiculoNotFoundException(Long id) {
        super("Vehículo no encontrado con id: " + id);
    }
}
