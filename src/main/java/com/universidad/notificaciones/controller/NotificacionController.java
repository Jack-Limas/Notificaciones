package com.universidad.notificaciones.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.universidad.notificaciones.model.*;
import com.universidad.notificaciones.service.NotificacionService;

@RestController
@RequestMapping("/notificaciones")
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    // =========================
    // CREAR
    // =========================

    @PostMapping("/pago")
    public NotificacionPago crearPago(@RequestBody NotificacionPago n) {
        return (NotificacionPago) service.guardar(n);
    }

    @PostMapping("/calificacion")
    public NotificacionCalificacion crearCalificacion(@RequestBody NotificacionCalificacion n) {
        return (NotificacionCalificacion) service.guardar(n);
    }

    @PostMapping("/cancelacion")
    public NotificacionCancelacion crearCancelacion(@RequestBody NotificacionCancelacion n) {
        return (NotificacionCancelacion) service.guardar(n);
    }

    @PostMapping("/evento")
    public NotificacionEvento crearEvento(@RequestBody NotificacionEvento n) {
        return (NotificacionEvento) service.guardar(n);
    }

    // =========================
    // LISTAR (IMPORTANTE)
    // =========================

    @GetMapping
    public List<Notificacion> listar() {
        return service.listar();
    }

    // =========================
    // ENVIAR
    // =========================

    @PostMapping("/{id}/enviar")
    public String enviar(@PathVariable Long id,
                         @RequestParam String canal) {

        service.enviar(id, canal);
        return "Notificación enviada correctamente";
    }
}