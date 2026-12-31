package com.svalero.gymcontrol.service;

import com.svalero.gymcontrol.domain.Socio;
import com.svalero.gymcontrol.repository.SocioRepository;
import org.springframework.stereotype.Service;

@Service
public class SocioService {

    private final SocioRepository socioRepository;

    public SocioService(SocioRepository socioRepository) {
        this.socioRepository = socioRepository;
    }

    public Iterable<Socio> obtenerTodos() {
        return socioRepository.findAll();
    }

    public Socio obtenerPorId(Long id) {
        return socioRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Socio no encontrado"));
    }

    public Socio guardar(Socio socio) {
        return socioRepository.save(socio);
    }

    public Socio desactivar(Long id) {
        Socio socio = obtenerPorId(id);
        socio.setActivo(false);
        return socioRepository.save(socio);
    }
}
