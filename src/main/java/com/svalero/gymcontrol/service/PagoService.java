package com.svalero.gymcontrol.service;

import com.svalero.gymcontrol.domain.Pago;
import com.svalero.gymcontrol.repository.PagoRepository;
import org.springframework.stereotype.Service;

@Service
public class PagoService {

    private final PagoRepository pagoRepository;

    public PagoService(PagoRepository pagoRepository) {
        this.pagoRepository = pagoRepository;
    }

    public Iterable<Pago> obtenerTodos() {
        return pagoRepository.findAll();
    }

    public Pago obtenerPorId(Long id) {
        return pagoRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Pago no encontrado"));
    }

    public Pago guardar(Pago pago) {
        return pagoRepository.save(pago);
    }
}
