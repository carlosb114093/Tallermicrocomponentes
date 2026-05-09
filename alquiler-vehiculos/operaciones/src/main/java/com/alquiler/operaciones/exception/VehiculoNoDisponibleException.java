package com.alquiler.operaciones.exception;

public class VehiculoNoDisponibleException extends RuntimeException {
    public VehiculoNoDisponibleException(Long id) {
        super("El vehículo con id " + id + " no está disponible para alquiler.");
    }
}
