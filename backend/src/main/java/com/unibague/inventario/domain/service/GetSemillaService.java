package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetSemillaService {

    private final SemillaRepository repository;

    public GetSemillaService(SemillaRepository repository) {
        this.repository = repository;
    }

    /** Obtiene una semilla por su código o lanza IllegalArgumentException si no existe. */
    public Semilla byCodigo(String codigo) {
        return repository.findByCodigo(codigo)
                .orElseThrow(() -> new IllegalArgumentException("La semilla con código '" + codigo + "' no existe"));
    }

    /** Lista todas las semillas. */
    public List<Semilla> all() {
        return repository.findAll();
    }
}
