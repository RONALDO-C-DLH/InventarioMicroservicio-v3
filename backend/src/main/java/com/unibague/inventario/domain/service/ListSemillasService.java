package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Caso de uso para listar semillas con filtros opcionales.
 */
import org.springframework.stereotype.Service;

@Service
public class ListSemillasService {

    private final SemillaRepository repository;

    public ListSemillasService(SemillaRepository repository) {
        this.repository = repository;
    }

    public List<Semilla> execute(String tipoSemilla, Double germinacionMin, LocalDateTime fechaDesde, LocalDateTime fechaHasta) {
        // Delegar la filtración al repositorio
        if (tipoSemilla == null && germinacionMin == null && fechaDesde == null && fechaHasta == null) {
            return repository.findAll();
        }
        return repository.findByFilter(tipoSemilla, germinacionMin, fechaDesde, fechaHasta);
    }
}