package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.SemillaNotFoundException;
import com.unibague.inventario.domain.port.SemillaRepository;

/**
 * Caso de uso para eliminar una semilla.
 */
import org.springframework.stereotype.Service;

@Service
public class DeleteSemillaService {

    private final SemillaRepository repository;

    public DeleteSemillaService(SemillaRepository repository) {
        this.repository = repository;
    }

    /**
     * Elimina la semilla con el código dado. Lanza excepción si no existe.
     *
     * @param codigo código de la semilla a eliminar
     */
    public void execute(String codigo) {
        if (!repository.existsByCodigo(codigo)) {
            throw new SemillaNotFoundException(codigo);
        }
        repository.deleteByCodigo(codigo);
    }
}