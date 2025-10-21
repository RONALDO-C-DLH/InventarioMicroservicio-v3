package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.ProveedorRepository;
import com.unibague.inventario.domain.port.SemillaRepository;
import org.springframework.stereotype.Service;

@Service
public class UpdateSemillaService {

    private final SemillaRepository repository;
    private final ProveedorRepository proveedorRepository;

    public UpdateSemillaService(SemillaRepository repository, ProveedorRepository proveedorRepository) {
        this.repository = repository;
        this.proveedorRepository = proveedorRepository;
    }

    public Semilla execute(String codigo, Semilla updated) {
        Semilla original = repository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("La semilla con código '" + codigo + "' no existe"));

        // El código de la ruta manda
        updated.setCodigo(codigo);

        // Validación de proveedor (obligatorio y existente)
        if (updated.getProveedorNit() == null || updated.getProveedorNit().isBlank()) {
            throw new IllegalArgumentException("El proveedorNit es obligatorio");
        }
        if (!proveedorRepository.existsByNit(updated.getProveedorNit())) {
            throw new IllegalArgumentException("El proveedor con NIT '" + updated.getProveedorNit() + "' no existe");
        }

        // Actualizar campos
        original.setNombre(updated.getNombre());
        original.setPrecio(updated.getPrecio());
        original.setStock(updated.getStock());
        original.setTipoSemilla(updated.getTipoSemilla());
        original.setPorcentajeGerminacion(updated.getPorcentajeGerminacion());
        original.setFechaIngreso(updated.getFechaIngreso());
        original.setProveedorNit(updated.getProveedorNit());

        repository.save(original);
        return original;
    }
}
