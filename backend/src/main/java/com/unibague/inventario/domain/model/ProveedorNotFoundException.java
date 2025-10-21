package com.unibague.inventario.domain.exception;

public class ProveedorNotFoundException extends RuntimeException {
    public ProveedorNotFoundException(String nit) {
        super("El proveedor con NIT '" + nit + "' no existe");
    }
}
