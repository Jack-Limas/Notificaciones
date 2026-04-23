package com.universidad.notificaciones.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity
@Data
public class NotificacionPago extends Notificacion {
    private double monto;
}