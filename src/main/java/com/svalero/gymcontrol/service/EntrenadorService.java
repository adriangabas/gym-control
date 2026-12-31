package com.svalero.gymcontrol.service;

import com.svalero.gymcontrol.domain.Entrenador;
import com.svalero.gymcontrol.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;

@Service
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public EntrenadorService(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    public Iterable<Entrenador> obtenerTodos() {
        return entrenadorRepository.findAll();
    }

    public Entrenador obtenerPorId(Long id) {
        return entrenadorRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Entrenador no encontrado"));
    }

    public Entrenador guardar(Entrenador entrenador) {
        return entrenadorRepository.save(entrenador);
    }

    public Entrenador desactivar(Long id) {
        Entrenador entrenador = obtenerPorId(id);
        entrenador.setActivo(false);
        return entrenadorRepository.save(entrenador);
    }
}
