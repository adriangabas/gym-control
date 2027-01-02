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

    public Socio actualizar(Long id, Socio datos) {
        Socio socio = obtenerPorId(id);

        socio.setNombre(datos.getNombre());
        socio.setApellidos(datos.getApellidos());
        socio.setEmail(datos.getEmail());
        socio.setTelefono(datos.getTelefono());
        socio.setFechaNacimiento(datos.getFechaNacimiento());
        socio.setFechaAlta(datos.getFechaAlta());
        socio.setActivo(datos.getActivo());

        return socioRepository.save(socio);
    }

    public void eliminar(Long id) {
        Socio socio = obtenerPorId(id);
        socioRepository.delete(socio);
    }

    public Socio desactivar(Long id) {
        Socio socio = obtenerPorId(id);
        socio.setActivo(false);
        return socioRepository.save(socio);
    }
}
