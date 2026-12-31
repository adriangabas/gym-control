package com.svalero.gymcontrol.controller;

import com.svalero.gymcontrol.domain.Clase;
import com.svalero.gymcontrol.service.ClaseService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clases")
public class ClaseController {

    private final ClaseService claseService;

    public ClaseController(ClaseService claseService) {
        this.claseService = claseService;
    }

    @GetMapping
    public Iterable<Clase> obtenerTodas() {
        return claseService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public Clase obtenerPorId(@PathVariable Long id) {
        return claseService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Clase guardar(@RequestBody Clase clase) {
        return claseService.guardar(clase);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        claseService.eliminar(id);
    }
}
