package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;
import com.unibague.inventario.domain.port.ProveedorRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateSemillaService {

    private final SemillaRepository repository;
    private final ProveedorRepository proveedorRepository;

    public CreateSemillaService(SemillaRepository repository, ProveedorRepository proveedorRepository) {
        this.repository = repository;
        this.proveedorRepository = proveedorRepository;
    }

    public Semilla execute(Semilla semilla) {
        // Validación básica
        if (semilla == null || semilla.getCodigo() == null || semilla.getCodigo().isBlank()) {
            throw new IllegalArgumentException("El código de la semilla es obligatorio");
        }
        if (semilla.getProveedorNit() == null || semilla.getProveedorNit().isBlank()) {
            throw new IllegalArgumentException("El proveedorNit es obligatorio");
        }
        // **NUEVO**: validar que el proveedor exista
        if (!proveedorRepository.existsByNit(semilla.getProveedorNit())) {
            throw new IllegalArgumentException("El proveedor con NIT '" + semilla.getProveedorNit() + "' no existe");
        }

        // Reglas adicionales si tienes (duplicado de código, etc.)
        repository.save(semilla);
        return semilla;
    }
}
