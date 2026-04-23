package com.universidad.notificaciones.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class NotificacionEvento extends Notificacion {
    private String nombreEvento;
}