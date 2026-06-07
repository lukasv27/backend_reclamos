package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Reclamos;

import com.example.demo.repository.ReclamosRepository;

@Service
public class ReclamoService {

    @Autowired
    private ReclamosRepository reclamoRepository;

    // Crear reclamo
    public Reclamos crearReclamo(Reclamos reclamos) {

        if (reclamos.getMotivo() == null || reclamos.getMotivo().trim().isEmpty()) {
            throw new RuntimeException("El motivo no puede estar vacío");
        }

        if (reclamos.getDescripcion() == null || reclamos.getDescripcion().trim().isEmpty()) {
            throw new RuntimeException("La descripción no puede estar vacía");
        }

        return reclamoRepository.save(reclamos);
    }

    // Listar todos los reclamos
    public List<Reclamos> obtenerReclamos() {
        return reclamoRepository.findAll();
    }

    // Buscar por ID
    public Reclamos obtenerReclamoPorId(Long id) {
        return reclamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamo no encontrado"));
    }

    // Eliminar
    public void eliminarReclamo(Long id) {
        reclamoRepository.deleteById(id);
    }
}