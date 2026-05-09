package com.alquiler.operaciones.controller;

import com.alquiler.operaciones.dto.CrearSolicitudDTO;
import com.alquiler.operaciones.dto.SolicitudDTO;
import com.alquiler.operaciones.service.SolicitudService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/operaciones")
public class SolicitudController {

    private final SolicitudService service;

    public SolicitudController(SolicitudService service) {
        this.service = service;
    }

    @GetMapping
    public List<SolicitudDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public SolicitudDTO obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    @PostMapping
    public ResponseEntity<SolicitudDTO> crear(@Valid @RequestBody CrearSolicitudDTO dto) {
        SolicitudDTO creada = service.crear(dto);
        return ResponseEntity
                .created(URI.create("/operaciones/" + creada.getId()))
                .body(creada);
    }

    @PutMapping("/{id}/cancelar")
    public SolicitudDTO cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }
}
