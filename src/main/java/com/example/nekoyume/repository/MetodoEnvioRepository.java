package com.example.nekoyume.repository;

import com.example.nekoyume.model.MetodoEnvio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MetodoEnvioRepository extends JpaRepository<MetodoEnvio, Long> {
}
