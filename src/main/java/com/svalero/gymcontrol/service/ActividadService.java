package com.svalero.gymcontrol.service;

import com.svalero.gymcontrol.domain.Actividad;
import com.svalero.gymcontrol.repository.ActividadRepository;
import org.springframework.stereotype.Service;

@Service
public class ActividadService {

    private final ActividadRepository actividadRepository;

    public ActividadService(ActividadRepository actividadRepository) {
        this.actividadRepository = actividadRepository;
    }

    public Iterable<Actividad> obtenerTodas() {
        return actividadRepository.findAll();
    }

    public Actividad obtenerPorId(Long id) {
        return actividadRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Actividad no encontrada"));
    }

    public Actividad guardar(Actividad actividad) {
        return actividadRepository.save(actividad);
    }

    public Actividad desactivar(Long id) {
        Actividad actividad = obtenerPorId(id);
        actividad.setActiva(false);
        return actividadRepository.save(actividad);
    }
}
