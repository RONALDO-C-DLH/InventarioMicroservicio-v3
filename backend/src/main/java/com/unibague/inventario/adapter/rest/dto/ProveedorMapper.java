package com.unibague.inventario.adapter.mapper;

import com.unibague.inventario.adapter.dto.ProveedorRequest;
import com.unibague.inventario.adapter.dto.ProveedorResponse;
import com.unibague.inventario.domain.model.Proveedor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Mapper simple sin librerías externas.
 */
public class ProveedorMapper {

    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public static Proveedor toDomain(ProveedorRequest req) {
        var proveedor = new Proveedor();
        proveedor.setNit(req.getNit());
        proveedor.setNombre(req.getNombre());
        proveedor.setCiudad(req.getCiudad());
        proveedor.setTelefono(req.getTelefono());
        // Parse de fecha ISO
        try {
            proveedor.setFechaRegistro(LocalDateTime.parse(req.getFechaRegistro(), ISO));
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("Fecha de registro inválida. Usa formato ISO-8601: yyyy-MM-ddTHH:mm:ss");
        }
        proveedor.setActivo(Boolean.TRUE.equals(req.getActivo()));
        return proveedor;
    }

    public static ProveedorResponse toResponse(Proveedor p) {
        return new ProveedorResponse(
                p.getNit(),
                p.getNombre(),
                p.getCiudad(),
                p.getTelefono(),
                p.getFechaRegistro() == null ? null : p.getFechaRegistro().format(ISO),
                p.isActivo()
        );
    }
}
