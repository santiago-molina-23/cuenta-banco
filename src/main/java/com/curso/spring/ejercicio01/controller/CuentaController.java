package com.curso.spring.ejercicio01.controller;

import com.curso.spring.ejercicio01.model.CuentaBancaria;
import com.curso.spring.ejercicio01.service.CuentaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cuentas")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @GetMapping
    public List<CuentaBancaria> listar() {
        return cuentaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CuentaBancaria> buscar(@PathVariable Long id) {
        return cuentaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public CuentaBancaria crear(@RequestBody CuentaBancaria cuenta) {
        return cuentaService.guardar(cuenta);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CuentaBancaria> actualizar(@PathVariable Long id, @RequestBody CuentaBancaria datos) {
        return cuentaService.buscarPorId(id).map(cuenta -> {
            cuenta.setTitular(datos.getTitular());
            cuenta.setNumeroCuenta(datos.getNumeroCuenta());
            cuenta.setSaldo(datos.getSaldo());
            return ResponseEntity.ok(cuentaService.guardar(cuenta));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cuentaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // POST /cuentas/transferir
    // Body: { "origen": "ES001", "destino": "ES002", "monto": 500.0 }
    @PostMapping("/transferir")
    public ResponseEntity<String> transferir(@RequestBody Map<String, Object> body) {
        String origen = (String) body.get("origen");
        String destino = (String) body.get("destino");
        double monto = ((Number) body.get("monto")).doubleValue();
        cuentaService.transferir(origen, destino, monto);
        return ResponseEntity.ok("Transferencia realizada correctamente");
    }
}
