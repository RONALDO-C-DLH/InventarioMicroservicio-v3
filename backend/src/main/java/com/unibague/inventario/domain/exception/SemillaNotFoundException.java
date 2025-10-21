package com.unibague.inventario.domain.exception;

/**
 * Excepción de dominio lanzada cuando no se encuentra una semilla con el código indicado.
 */
public class SemillaNotFoundException extends RuntimeException {
    public SemillaNotFoundException(String codigo) {
        super("La semilla con código '" + codigo + "' no existe");
    }
}