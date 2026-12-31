package com.svalero.gymcontrol.controller;

import com.svalero.gymcontrol.domain.Socio;
import com.svalero.gymcontrol.service.SocioService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/socios")
public class SocioController {

    private final SocioService socioService;

    public SocioController(SocioService socioService) {
        this.socioService = socioService;
    }

    @GetMapping
    public Iterable<Socio> obtenerTodos() {
        return socioService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public Socio obtenerPorId(@PathVariable Long id) {
        return socioService.obtenerPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Socio guardar(@RequestBody Socio socio) {
        return socioService.guardar(socio);
    }

    @PutMapping("/{id}/desactivar")
    public Socio desactivar(@PathVariable Long id) {
        return socioService.desactivar(id);
    }
}
