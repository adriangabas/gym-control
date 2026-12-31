package com.svalero.gymcontrol.service;

import com.svalero.gymcontrol.domain.Reserva;
import com.svalero.gymcontrol.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public Iterable<Reserva> obtenerTodas() {
        return reservaRepository.findAll();
    }

    public Reserva obtenerPorId(Long id) {
        return reservaRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Reserva no encontrada"));
    }

    public Reserva guardar(Reserva reserva) {
        return reservaRepository.save(reserva);
    }

    public Reserva cancelar(Long id) {
        Reserva reserva = obtenerPorId(id);

        reserva.setEstado("CANCELADA");
        reserva.setFechaCancelacion(LocalDateTime.now());

        return reservaRepository.save(reserva);
    }
}
