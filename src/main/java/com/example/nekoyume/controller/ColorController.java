package com.example.nekoyume.controller;

import com.example.nekoyume.model.Color;
import com.example.nekoyume.repository.ColorRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/colores")
public class ColorController {

    @Autowired
    private ColorRepository colorRepository;

    @GetMapping
    public List<Color> listar() {
        return colorRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Color> obtener(@PathVariable Long id) {
        return colorRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Color crear(@RequestBody Color color) {
        return colorRepository.save(color);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Color> actualizar(@PathVariable Long id, @RequestBody Color color) {
        if (!colorRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        color.setId(id);
        return ResponseEntity.ok(colorRepository.save(color));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!colorRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        colorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}