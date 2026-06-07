package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Reclamos;
import com.example.demo.services.ReclamoService;

@RestController
@RequestMapping("/api/reclamos")
@CrossOrigin(origins = "*")
public class ReclamoController {

    @Autowired
    private ReclamoService reclamoService;

    @PostMapping
    public Reclamos crearReclamo(@RequestBody Reclamos reclamo) {
        return reclamoService.crearReclamo(reclamo);
    }

    @GetMapping
    public List<Reclamos> obtenerReclamos() {
        return reclamoService.obtenerReclamos();
    }

    @GetMapping("/{id}")
    public Reclamos obtenerReclamoPorId(@PathVariable Long id) {
        return reclamoService.obtenerReclamoPorId(id);
    }

    @DeleteMapping("/{id}")
    public void eliminarReclamo(@PathVariable Long id) {
        reclamoService.eliminarReclamo(id);
    }
}
