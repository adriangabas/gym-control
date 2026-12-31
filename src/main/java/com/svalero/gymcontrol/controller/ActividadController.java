package com.svalero.gymcontrol.controller;

import com.svalero.gymcontrol.domain.Actividad;
import com.svalero.gymcontrol.service.ActividadService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/actividades")
public class ActividadController {

    private final ActividadService actividadService;

    public ActividadController(ActividadService actividadService) {
        this.actividadService = actividadService;
    }

    @GetMapping
    public Iterable<Actividad> obtenerTodas() {
        return actividadService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Actividad obtenerPorId(@PathVariable Long id) {
        return actividadService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Actividad guardar(@RequestBody Actividad actividad) {
        return actividadService.guardar(actividad);
    }

    @PutMapping("/{id}/desactivar")
    public Actividad desactivar(@PathVariable Long id) {
        return actividadService.desactivar(id);
    }
}
