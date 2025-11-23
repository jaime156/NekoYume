package com.example.nekoyume.controller;

import com.example.nekoyume.model.Origen;
import com.example.nekoyume.repository.OrigenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/origenes")
public class OrigenController {

    @Autowired
    private OrigenRepository origenRepository;

    @GetMapping
    public List<Origen> getAll() {
        return origenRepository.findAll();
    }

    @GetMapping("/{id}")
    public Origen getById(@PathVariable Long id) {
        return origenRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Origen no encontrado"));
    }

    @PostMapping
    public Origen create(@RequestBody Origen origen) {
        return origenRepository.save(origen);
    }

    @PutMapping("/{id}")
    public Origen update(@PathVariable Long id, @RequestBody Origen data) {
        Origen existente = origenRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Origen no encontrado"));

        existente.setPais(data.getPais());

        return origenRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        origenRepository.deleteById(id);
    }
}
