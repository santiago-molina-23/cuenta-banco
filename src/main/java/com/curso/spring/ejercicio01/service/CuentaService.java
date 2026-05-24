package com.curso.spring.ejercicio01.service;

import com.curso.spring.ejercicio01.model.CuentaBancaria;
import com.curso.spring.ejercicio01.repository.CuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CuentaService {

    private final CuentaRepository cuentaRepository;

    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public List<CuentaBancaria> listarTodas() {
        return cuentaRepository.findAll();
    }

    public Optional<CuentaBancaria> buscarPorId(Long id) {
        return cuentaRepository.findById(id);
    }

    public CuentaBancaria guardar(CuentaBancaria cuenta) {
        return cuentaRepository.save(cuenta);
    }

    public void eliminar(Long id) {
        cuentaRepository.deleteById(id);
    }

    @Transactional
    public void transferir(String numeroOrigen, String numeroDestino, double monto) {
        CuentaBancaria origen = cuentaRepository.findByNumeroCuenta(numeroOrigen)
                .orElseThrow(() -> new RuntimeException("Cuenta origen no encontrada: " + numeroOrigen));
        CuentaBancaria destino = cuentaRepository.findByNumeroCuenta(numeroDestino)
                .orElseThrow(() -> new RuntimeException("Cuenta destino no encontrada: " + numeroDestino));

        if (origen.getSaldo() < monto) {
            throw new RuntimeException("Saldo insuficiente en cuenta: " + numeroOrigen);
        }

        origen.setSaldo(origen.getSaldo() - monto);
        destino.setSaldo(destino.getSaldo() + monto);

        cuentaRepository.save(origen);
        cuentaRepository.save(destino);
    }
}
