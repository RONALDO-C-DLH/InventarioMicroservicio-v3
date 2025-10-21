package com.unibague.inventario.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Entidad de dominio: Proveedor (objeto maestro).
 * Cumple con los tipos requeridos: String, boolean, LocalDateTime.
 */
public class Proveedor {
    private String nit;                 // ID (String)
    private String nombre;              // String
    private String ciudad;              // String
    private String telefono;            // String
    private LocalDateTime fechaRegistro;// LocalDateTime
    private boolean activo;             // boolean (tipo adicional)

    public Proveedor() {}

    public Proveedor(String nit, String nombre, String ciudad, String telefono,
                     LocalDateTime fechaRegistro, boolean activo) {
        this.nit = nit;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.telefono = telefono;
        this.fechaRegistro = fechaRegistro;
        this.activo = activo;
    }

    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Proveedor)) return false;
        Proveedor that = (Proveedor) o;
        return Objects.equals(nit, that.nit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nit);
    }
}
