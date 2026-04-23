package com.universidad.notificaciones.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class NotificacionCancelacion extends Notificacion {
    private String motivo;
}