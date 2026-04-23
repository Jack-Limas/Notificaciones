package com.universidad.notificaciones.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.universidad.notificaciones.model.Notificacion;
import com.universidad.notificaciones.repository.NotificacionRepository;
import com.universidad.notificaciones.strategy.*;
import com.universidad.notificaciones.enums.EstadoNotificacion;

@Service
public class NotificacionService {

    private final NotificacionRepository repo;
    private final EmailEnvio email;
    private final SMSEnvio sms;
    private final AppEnvio app;

    public NotificacionService(NotificacionRepository repo,
                               EmailEnvio email,
                               SMSEnvio sms,
                               AppEnvio app) {
        this.repo = repo;
        this.email = email;
        this.sms = sms;
        this.app = app;
    }

    // Guardar
    public Notificacion guardar(Notificacion n) {
        return repo.save(n);
    }

    // Listar (NUEVO)
    public List<Notificacion> listar() {
        return repo.findAll();
    }

    // Enviar
    public void enviar(Long id, String canal) {

        Notificacion n = repo.findById(id).orElseThrow();

        switch (canal.toLowerCase()) {
            case "email":
                n.enviar(email);
                break;
            case "sms":
                n.enviar(sms);
                break;
            case "app":
                n.enviar(app);
                break;
            default:
                throw new RuntimeException("Canal no válido");
        }

        n.setEstado(EstadoNotificacion.ENVIADO);
        repo.save(n);
    }
}