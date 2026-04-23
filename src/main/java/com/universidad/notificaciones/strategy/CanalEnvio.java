package com.universidad.notificaciones.strategy;

import com.universidad.notificaciones.model.Notificacion;

public interface CanalEnvio {
    void enviar(Notificacion notificacion);
}