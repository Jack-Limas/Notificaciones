package com.universidad.notificaciones.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class NotificacionCalificacion extends Notificacion {
    private double nota;
}