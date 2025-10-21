package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.ProveedorNotFoundException;
import com.unibague.inventario.domain.model.Proveedor;
import com.unibague.inventario.domain.port.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetProveedorService {
    private final ProveedorRepository repository;

    public GetProveedorService(ProveedorRepository repository) {
        this.repository = repository;
    }

    public Proveedor byNit(String nit) {
        return repository.findByNit(nit).orElseThrow(() -> new ProveedorNotFoundException(nit));
    }

    public List<Proveedor> byNombre(String nombre) {
        return repository.findByNombre(nombre);
    }

    public List<Proveedor> byCiudad(String ciudad) {
        return repository.findByCiudad(ciudad);
    }

    public List<Proveedor> all() {
        return repository.findAll();
    }

    public List<Proveedor> byActivo(Boolean activo) {
        return repository.findByActivo(activo);
    }
}
