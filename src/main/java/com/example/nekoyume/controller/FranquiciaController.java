package com.example.nekoyume.controller;

import com.example.nekoyume.model.Franquicia;
import com.example.nekoyume.repository.FranquiciaRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/franquicias")
public class FranquiciaController {

    @Autowired
    private FranquiciaRepository franquiciaRepository;

    @GetMapping
    public List<Franquicia> listar() {
        return franquiciaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Franquicia> obtener(@PathVariable Long id) {
        return franquiciaRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Franquicia crear(@RequestBody Franquicia franquicia) {
        return franquiciaRepository.save(franquicia);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Franquicia> actualizar(@PathVariable Long id, @RequestBody Franquicia franquicia) {
        if (!franquiciaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        franquicia.setId(id);
        return ResponseEntity.ok(franquiciaRepository.save(franquicia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!franquiciaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        franquiciaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
