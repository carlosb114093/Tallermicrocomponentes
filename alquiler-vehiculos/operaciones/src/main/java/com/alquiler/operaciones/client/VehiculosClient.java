package com.alquiler.operaciones.client;

import com.alquiler.operaciones.dto.CambioEstadoDTO;
import com.alquiler.operaciones.dto.VehiculoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "vehiculos")
public interface VehiculosClient {

    @GetMapping("/vehiculos/{id}")
    VehiculoDTO getVehiculo(@PathVariable("id") Long id);

    @PatchMapping("/vehiculos/{id}/estado")
    VehiculoDTO cambiarEstado(@PathVariable("id") Long id,
                              @RequestBody CambioEstadoDTO body);
}
