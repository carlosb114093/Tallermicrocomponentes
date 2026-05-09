package com.alquiler.operaciones.repository;

import com.alquiler.operaciones.model.SolicitudAlquiler;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudRepository extends JpaRepository<SolicitudAlquiler, Long> {
}
