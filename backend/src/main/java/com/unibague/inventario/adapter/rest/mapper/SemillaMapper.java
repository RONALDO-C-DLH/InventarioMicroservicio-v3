package com.unibague.inventario.adapter.mapper;

import com.unibague.inventario.adapter.dto.SemillaRequest;
import com.unibague.inventario.adapter.dto.SemillaResponse;
import com.unibague.inventario.domain.model.Semilla;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class SemillaMapper {

    private static final DateTimeFormatter ISO = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    public static Semilla toDomain(SemillaRequest req) {
        Semilla s = new Semilla();
        s.setCodigo(req.getCodigo());
        s.setNombre(req.getNombre());
        s.setPrecio(req.getPrecio() == null ? 0.0 : req.getPrecio());
        s.setStock(req.getStock() == null ? 0 : req.getStock());
        s.setTipoSemilla(req.getTipoSemilla());
        s.setPorcentajeGerminacion(req.getPorcentajeGerminacion() == null ? 0.0 : req.getPorcentajeGerminacion());
        s.setProveedorNit(req.getProveedorNit());

        if (req.getFechaIngreso() != null && !req.getFechaIngreso().isBlank()) {
            try {
                s.setFechaIngreso(LocalDateTime.parse(req.getFechaIngreso(), ISO));
            } catch (DateTimeParseException ex) {
                throw new IllegalArgumentException("Fecha de ingreso inválida. Usa ISO-8601: yyyy-MM-ddTHH:mm:ss");
            }
        } else {
            s.setFechaIngreso(null);
        }
        return s;
    }

    public static SemillaResponse toResponse(Semilla s) {
        String fecha = s.getFechaIngreso() == null ? null : s.getFechaIngreso().format(ISO);
        return new SemillaResponse(
                s.getCodigo(),
                s.getNombre(),
                s.getPrecio(),
                s.getStock(),
                s.getTipoSemilla(),
                s.getPorcentajeGerminacion(),
                s.getProveedorNit(),
                fecha
        );
        // Nota: si quieres redondear decimales o formatear, hazlo aquí.
    }
}
