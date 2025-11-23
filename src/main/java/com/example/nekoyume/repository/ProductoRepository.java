package com.example.nekoyume.repository;

import com.example.nekoyume.model.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Filtros por catálogos
    List<Producto> findByMarca_Id(Long marcaId);

    List<Producto> findByCategoria_Id(Long categoriaId);

    List<Producto> findByColor_Id(Long colorId);

    List<Producto> findByMaterial_Id(Long materialId);

    List<Producto> findByPersonaje_Id(Long personajeId);

    // Para filtrar por franquicia a través del personaje
    List<Producto> findByPersonaje_Franquicia_Id(Long franquiciaId);
}
