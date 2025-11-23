package com.example.nekoyume.controller;

import com.example.nekoyume.model.MetodoEnvio;
import com.example.nekoyume.repository.MetodoEnvioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/metodos-envio")
public class MetodoEnvioController {

    @Autowired
    private MetodoEnvioRepository metodoEnvioRepository;

    @GetMapping
    public List<MetodoEnvio> getAll() {
        return metodoEnvioRepository.findAll();
    }

    @GetMapping("/{id}")
    public MetodoEnvio getById(@PathVariable Long id) {
        return metodoEnvioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Método de envío no encontrado"));
    }

    @PostMapping
    public MetodoEnvio create(@RequestBody MetodoEnvio metodoEnvio) {
        return metodoEnvioRepository.save(metodoEnvio);
    }

    @PutMapping("/{id}")
    public MetodoEnvio update(@PathVariable Long id, @RequestBody MetodoEnvio data) {
        MetodoEnvio existente = metodoEnvioRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Método de envío no encontrado"));

        existente.setNombre(data.getNombre());

        return metodoEnvioRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        metodoEnvioRepository.deleteById(id);
    }
}