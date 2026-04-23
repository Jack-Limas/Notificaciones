package com.universidad.notificaciones.strategy;

import org.springframework.stereotype.Service;
import com.universidad.notificaciones.model.Notificacion;

@Service
public class EmailEnvio implements CanalEnvio {

    @Override
    public void enviar(Notificacion notificacion) {
        System.out.println("📧 Enviando EMAIL a " + notificacion.getDestinatario());
    }
}