package com.universidad.notificaciones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.universidad.notificaciones.model.Notificacion;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
}