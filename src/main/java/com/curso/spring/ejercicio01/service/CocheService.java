package com.curso.spring.ejercicio01.service;

import com.curso.spring.ejercicio01.model.Coche;
import com.curso.spring.ejercicio01.repository.CocheRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CocheService {

    private final CocheRepository cocheRepository;

    public CocheService(CocheRepository cocheRepository) {
        this.cocheRepository = cocheRepository;
    }

    public List<Coche> listarTodos() {
        return cocheRepository.findAll();
    }

    public Optional<Coche> buscarPorId(Long id) {
        return cocheRepository.findById(id);
    }

    public Coche guardar(Coche coche) {
        return cocheRepository.save(coche);
    }

    public void eliminar(Long id) {
        cocheRepository.deleteById(id);
    }
}
