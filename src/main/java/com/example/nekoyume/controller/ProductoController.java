package com.example.nekoyume.controller;

import com.example.nekoyume.model.Producto;
import com.example.nekoyume.repository.ProductoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*") // luego puedes limitar a tu dominio de Vercel
@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // GET /api/v1/productos  (con filtros opcionales)
    @GetMapping
    public List<Producto> listar(
            @RequestParam(required = false) Long marcaId,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long colorId,
            @RequestParam(required = false) Long materialId,
            @RequestParam(required = false) Long personajeId,
            @RequestParam(required = false) Long franquiciaId
    ) {
        if (marcaId != null) {
            return productoRepository.findByMarca_Id(marcaId);
        }
        if (categoriaId != null) {
            return productoRepository.findByCategoria_Id(categoriaId);
        }
        if (colorId != null) {
            return productoRepository.findByColor_Id(colorId);
        }
        if (materialId != null) {
            return productoRepository.findByMaterial_Id(materialId);
        }
        if (personajeId != null) {
            return productoRepository.findByPersonaje_Id(personajeId);
        }
        if (franquiciaId != null) {
            return productoRepository.findByPersonaje_Franquicia_Id(franquiciaId);
        }

        // sin filtros → todos los productos
        return productoRepository.findAll();
    }

    // GET /api/v1/productos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        Optional<Producto> producto = productoRepository.findById(id);
        return producto.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/v1/productos
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    // PUT /api/v1/productos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        producto.setId(id);
        Producto actualizado = productoRepository.save(producto);
        return ResponseEntity.ok(actualizado);
    }

    // DELETE /api/v1/productos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
