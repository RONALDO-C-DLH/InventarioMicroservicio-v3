package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.ProveedorNotFoundException;
import com.unibague.inventario.domain.model.Proveedor;
import com.unibague.inventario.domain.port.ProveedorRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateProveedorService {
    private final ProveedorRepository repository;

    public UpdateProveedorService(ProveedorRepository repository) {
        this.repository = repository;
    }

    public Proveedor execute(String nit, Proveedor updated) {
        var original = repository.findByNit(nit).orElseThrow(() -> new ProveedorNotFoundException(nit));

        // El NIT de la ruta manda (no se cambia el ID)
        updated.setNit(nit);

        original.setNombre(updated.getNombre());
        original.setCiudad(updated.getCiudad());
        original.setTelefono(updated.getTelefono());
        original.setFechaRegistro(updated.getFechaRegistro());
        original.setActivo(updated.isActivo());

        repository.save(original);
        return original;
    }
}
