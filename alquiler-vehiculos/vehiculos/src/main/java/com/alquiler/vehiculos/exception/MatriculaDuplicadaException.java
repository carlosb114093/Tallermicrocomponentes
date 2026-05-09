package com.alquiler.vehiculos.exception;

public class MatriculaDuplicadaException extends RuntimeException {
    public MatriculaDuplicadaException(String matricula) {
        super("Ya existe un vehículo con la matrícula: " + matricula);
    }
}
