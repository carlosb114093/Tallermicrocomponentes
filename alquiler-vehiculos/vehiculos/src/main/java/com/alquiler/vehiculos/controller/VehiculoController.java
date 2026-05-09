package com.alquiler.vehiculos.controller;

import com.alquiler.vehiculos.dto.CambioEstadoDTO;
import com.alquiler.vehiculos.dto.VehiculoDTO;
import com.alquiler.vehiculos.model.TipoVehiculo;
import com.alquiler.vehiculos.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/vehiculos")
public class VehiculoController {

    private final VehiculoService service;

    public VehiculoController(VehiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<VehiculoDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public VehiculoDTO obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @GetMapping("/disponibles")
    public List<VehiculoDTO> disponibles() {
        return service.disponibles();
    }

    @GetMapping("/buscar")
    public List<VehiculoDTO> buscar(@RequestParam(required = false) String marca,
                                    @RequestParam(required = false) TipoVehiculo tipo) {
        return service.buscar(marca, tipo);
    }

    @PostMapping
    public ResponseEntity<VehiculoDTO> crear(@Valid @RequestBody VehiculoDTO dto) {
        VehiculoDTO creado = service.crear(dto);
        return ResponseEntity
                .created(URI.create("/vehiculos/" + creado.getId()))
                .body(creado);
    }

    @PutMapping("/{id}")
    public VehiculoDTO actualizar(@PathVariable Long id, @Valid @RequestBody VehiculoDTO dto) {
        return service.actualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }

    @PatchMapping("/{id}/estado")
    public VehiculoDTO cambiarEstado(@PathVariable Long id, @Valid @RequestBody CambioEstadoDTO body) {
        return service.cambiarEstado(id, body.getDisponible());
    }
}
