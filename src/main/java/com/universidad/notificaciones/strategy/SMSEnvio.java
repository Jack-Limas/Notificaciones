package com.universidad.notificaciones.strategy;

import org.springframework.stereotype.Service;
import com.universidad.notificaciones.model.Notificacion;

@Service
public class SMSEnvio implements CanalEnvio {

    @Override
    public void enviar(Notificacion notificacion) {
        System.out.println("📱 Enviando SMS a " + notificacion.getDestinatario());
    }
}