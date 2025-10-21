package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.ProveedorNotFoundException;
import com.unibague.inventario.domain.port.ProveedorRepository;
import org.springframework.stereotype.Service;

@Service
public class DeleteProveedorService {
    private final ProveedorRepository repository;

    public DeleteProveedorService(ProveedorRepository repository) {
        this.repository = repository;
    }

    public void execute(String nit) {
        if (repository.findByNit(nit).isEmpty()) {
            throw new ProveedorNotFoundException(nit);
        }
        repository.delete(nit);
    }
}
