package com.universidad.notificaciones.strategy;

import org.springframework.stereotype.Service;
import com.universidad.notificaciones.model.Notificacion;

@Service
public class AppEnvio implements CanalEnvio {

    @Override
    public void enviar(Notificacion notificacion) {
        System.out.println("📲 Enviando notificación APP");
    }
}