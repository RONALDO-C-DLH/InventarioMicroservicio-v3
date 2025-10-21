package com.unibague.inventario.domain.exception;

public class ProveedorAlreadyExistsException extends RuntimeException {
    public ProveedorAlreadyExistsException(String nit) {
        super("Ya existe un proveedor con NIT '" + nit + "'");
    }
}
