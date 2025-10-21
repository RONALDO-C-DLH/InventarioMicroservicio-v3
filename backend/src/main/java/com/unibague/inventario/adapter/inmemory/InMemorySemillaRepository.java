package com.unibague.inventario.adapter.inmemory;

import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

/**
 * Implementación en memoria de {@link SemillaRepository}. Utiliza un
 * ConcurrentHashMap para almacenar las semillas usando el código como clave.
 */
@Repository
public class InMemorySemillaRepository implements SemillaRepository {

    private final Map<String, Semilla> storage = new ConcurrentHashMap<>();

    @Override
    public void save(Semilla semilla) {
        storage.put(semilla.getCodigo(), semilla);
    }

    @Override
    public boolean existsByCodigo(String codigo) {
        return storage.containsKey(codigo);
    }

    @Override
    public Optional<Semilla> findByCodigo(String codigo) {
        return Optional.ofNullable(storage.get(codigo));
    }

    @Override
    public void update(Semilla semilla) {
        storage.put(semilla.getCodigo(), semilla);
    }

    @Override
    public void deleteByCodigo(String codigo) {
        storage.remove(codigo);
    }

    @Override
    public List<Semilla> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<Semilla> findByFilter(String tipoSemilla, Double germinacionMin,
                                      LocalDateTime fechaDesde, LocalDateTime fechaHasta) {
        List<Semilla> result = new ArrayList<>();
        for (Semilla s : storage.values()) {
            boolean matches = true;
            if (tipoSemilla != null && !tipoSemilla.isBlank()) {
                matches &= s.getTipoSemilla() != null && s.getTipoSemilla().equalsIgnoreCase(tipoSemilla);
            }
            if (germinacionMin != null) {
                matches &= s.getPorcentajeGerminacion() >= germinacionMin;
            }
            if (fechaDesde != null) {
                LocalDateTime fi = s.getFechaIngreso();
                if (fi == null || fi.isBefore(fechaDesde)) {
                    matches = false;
                }
            }
            if (fechaHasta != null) {
                LocalDateTime fi = s.getFechaIngreso();
                if (fi == null || fi.isAfter(fechaHasta)) {
                    matches = false;
                }
            }
            if (matches) {
                result.add(s);
            }
        }
        return result;
    }
}