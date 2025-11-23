package com.example.nekoyume.controller;

import com.example.nekoyume.model.MetodoPago;
import com.example.nekoyume.repository.MetodoPagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/metodos-pago")
public class MetodoPagoController {

    @Autowired
    private MetodoPagoRepository metodoPagoRepository;

    @GetMapping
    public List<MetodoPago> getAll() {
        return metodoPagoRepository.findAll();
    }

    @GetMapping("/{id}")
    public MetodoPago getById(@PathVariable Long id) {
        return metodoPagoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Método de pago no encontrado"));
    }

    @PostMapping
    public MetodoPago create(@RequestBody MetodoPago metodoPago) {
        return metodoPagoRepository.save(metodoPago);
    }

    @PutMapping("/{id}")
    public MetodoPago update(@PathVariable Long id, @RequestBody MetodoPago data) {
        MetodoPago existente = metodoPagoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Método de pago no encontrado"));

        existente.setNombre(data.getNombre());

        return metodoPagoRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        metodoPagoRepository.deleteById(id);
    }
}