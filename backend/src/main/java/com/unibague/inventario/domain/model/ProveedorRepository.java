package com.unibague.inventario.domain.port;

import com.unibague.inventario.domain.model.Proveedor;

import java.util.List;
import java.util.Optional;

public interface ProveedorRepository {
    boolean existsByNit(String nit);
    Optional<Proveedor> findByNit(String nit);
    void save(Proveedor proveedor);
    void delete(String nit);

    List<Proveedor> findAll();

    // Búsquedas por criterios (para cumplir la actividad)
    List<Proveedor> findByNombre(String nombre);
    List<Proveedor> findByCiudad(String ciudad);
    List<Proveedor> findByActivo(Boolean activo);
}
