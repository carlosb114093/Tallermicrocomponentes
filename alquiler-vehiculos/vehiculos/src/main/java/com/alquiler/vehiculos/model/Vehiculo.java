package com.alquiler.vehiculos.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "vehiculos",
       uniqueConstraints = @UniqueConstraint(columnNames = "matricula"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 60)
    private String marca;

    @NotBlank
    @Column(nullable = false, length = 60)
    private String modelo;

    @NotBlank
    @Column(nullable = false, length = 12, unique = true)
    private String matricula;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoVehiculo tipo;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "precio_dia", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioDia;

    @Column(nullable = false)
    private boolean disponible = true;
}
