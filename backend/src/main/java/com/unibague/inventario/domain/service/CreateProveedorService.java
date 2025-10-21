package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.ProveedorAlreadyExistsException;
import com.unibague.inventario.domain.model.Proveedor;
import com.unibague.inventario.domain.port.ProveedorRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateProveedorService {
    private final ProveedorRepository repository;

    public CreateProveedorService(ProveedorRepository repository) {
        this.repository = repository;
    }

    public Proveedor execute(Proveedor proveedor) {
        if (proveedor == null || proveedor.getNit() == null || proveedor.getNit().isBlank()) {
            throw new IllegalArgumentException("El NIT del proveedor es obligatorio");
        }
        if (repository.existsByNit(proveedor.getNit())) {
            throw new ProveedorAlreadyExistsException(proveedor.getNit());
        }
        repository.save(proveedor);
        return proveedor;
    }
}
