package com.curso.spring.ejercicio01.repository;

import com.curso.spring.ejercicio01.model.Coche;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CocheRepository extends JpaRepository<Coche, Long> {
}
