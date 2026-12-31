package com.svalero.gymcontrol.controller;

import com.svalero.gymcontrol.domain.Entrenador;
import com.svalero.gymcontrol.service.EntrenadorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/entrenadores")
public class EntrenadorController {

    private final EntrenadorService entrenadorService;

    public EntrenadorController(EntrenadorService entrenadorService) {
        this.entrenadorService = entrenadorService;
    }

    @GetMapping
    public Iterable<Entrenador> obtenerTodos() {
        return entrenadorService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Entrenador obtenerPorId(@PathVariable Long id) {
        return entrenadorService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entrenador guardar(@RequestBody Entrenador entrenador) {
        return entrenadorService.guardar(entrenador);
    }

    @PutMapping("/{id}/desactivar")
    public Entrenador desactivar(@PathVariable Long id) {
        return entrenadorService.desactivar(id);
    }
}
