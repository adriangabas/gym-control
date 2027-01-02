package com.svalero.gymcontrol.service;

import com.svalero.gymcontrol.domain.Clase;
import com.svalero.gymcontrol.repository.ClaseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ClaseService {

    private final ClaseRepository claseRepository;

    public ClaseService(ClaseRepository claseRepository) {
        this.claseRepository = claseRepository;
    }

    public Iterable<Clase> obtenerTodas() {
        return claseRepository.findAll();
    }

    public Clase obtenerPorId(Long id) {
        return claseRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Clase no encontrada"
                        ));
    }

    public Clase guardar(Clase clase) {
        return claseRepository.save(clase);
    }

    public void eliminar(Long id) {
        Clase clase = obtenerPorId(id);
        claseRepository.delete(clase);
    }
}