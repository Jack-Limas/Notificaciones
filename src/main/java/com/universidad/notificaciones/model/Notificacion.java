package com.universidad.notificaciones.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import com.universidad.notificaciones.enums.EstadoNotificacion;
import com.universidad.notificaciones.strategy.CanalEnvio;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public abstract class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    private String destinatario;
    private String mensaje;
    private LocalDateTime fechaEnvio;

    @Enumerated(EnumType.STRING)
    private EstadoNotificacion estado;

    // SEGÚN TU UML
    public void enviar(CanalEnvio canal) {
        canal.enviar(this);
    }
}