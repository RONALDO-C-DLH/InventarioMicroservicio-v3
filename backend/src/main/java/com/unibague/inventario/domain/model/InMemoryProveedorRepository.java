package com.unibague.inventario.adapter.inmemory;

import com.unibague.inventario.domain.model.Proveedor;
import com.unibague.inventario.domain.port.ProveedorRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class InMemoryProveedorRepository implements ProveedorRepository {

    private final Map<String, Proveedor> data = new ConcurrentHashMap<>();

    @Override
    public boolean existsByNit(String nit) {
        return data.containsKey(nit);
    }

    @Override
    public java.util.Optional<Proveedor> findByNit(String nit) {
        return java.util.Optional.ofNullable(data.get(nit));
    }

    @Override
    public void save(Proveedor proveedor) {
        data.put(proveedor.getNit(), proveedor);
    }

    @Override
    public void delete(String nit) {
        data.remove(nit);
    }

    @Override
    public List<Proveedor> findAll() {
        return List.copyOf(data.values());
    }

    @Override
    public List<Proveedor> findByNombre(String nombre) {
        return data.values().stream()
                .filter(p -> p.getNombre() != null && p.getNombre().equalsIgnoreCase(nombre))
                .collect(Collectors.toList());
    }

    @Override
    public List<Proveedor> findByCiudad(String ciudad) {
        return data.values().stream()
                .filter(p -> p.getCiudad() != null && p.getCiudad().equalsIgnoreCase(ciudad))
                .collect(Collectors.toList());
    }

    @Override
    public List<Proveedor> findByActivo(Boolean activo) {
        return data.values().stream()
                .filter(p -> activo == null || p.isActivo() == activo)
                .collect(Collectors.toList());
    }
}
