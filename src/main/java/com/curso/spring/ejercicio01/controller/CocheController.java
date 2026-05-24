package com.curso.spring.ejercicio01.controller;

import com.curso.spring.ejercicio01.model.Coche;
import com.curso.spring.ejercicio01.service.CocheService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coches")
public class CocheController {

    private final CocheService cocheService;

    public CocheController(CocheService cocheService) {
        this.cocheService = cocheService;
    }

    @GetMapping
    public List<Coche> listar() {
        return cocheService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coche> buscar(@PathVariable Long id) {
        return cocheService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Coche crear(@RequestBody Coche coche) {
        return cocheService.guardar(coche);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coche> actualizar(@PathVariable Long id, @RequestBody Coche datos) {
        return cocheService.buscarPorId(id).map(coche -> {
            coche.setMarca(datos.getMarca());
            coche.setModelo(datos.getModelo());
            coche.setAnio(datos.getAnio());
            return ResponseEntity.ok(cocheService.guardar(coche));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cocheService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
