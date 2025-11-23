package com.example.nekoyume.repository;

import com.example.nekoyume.model.Origen;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrigenRepository extends JpaRepository<Origen, Long> {
}
