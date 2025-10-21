package com.unibague.inventario.domain.exception;

/**
 * Excepción de dominio lanzada cuando se intenta crear una semilla con un código
 * que ya está registrado.
 */
public class SemillaAlreadyExistsException extends RuntimeException {
    public SemillaAlreadyExistsException(String codigo) {
        super("Ya existe una semilla con el código '" + codigo + "'");
    }
}