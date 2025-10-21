package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.model.Proveedor;
import com.unibague.inventario.domain.port.ProveedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListProveedoresService {
    private final ProveedorRepository repository;

    public ListProveedoresService(ProveedorRepository repository) {
        this.repository = repository;
    }

    public List<Proveedor> execute(String ciudad, Boolean activo) {
        if (ciudad == null && activo == null) {
            return repository.findAll();
        }
        if (ciudad != null && activo == null) {
            return repository.findByCiudad(ciudad);
        }
        if (ciudad == null) {
            return repository.findByActivo(activo);
        }
        // combinar filtros: ciudad + activo
        return repository.findByCiudad(ciudad).stream()
                .filter(p -> p.isActivo() == activo)
                .toList();
    }
}
