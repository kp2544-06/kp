package com.example.ewaste.repository;

import com.example.ewaste.model.Ewaste;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EwasteRepository extends JpaRepository<Ewaste, Long> {
}
