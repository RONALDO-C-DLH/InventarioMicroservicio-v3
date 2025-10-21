package com.unibague.inventario.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Dominio de la entidad Semilla. Esta clase representa una semilla de uso
 * agrícola dentro del inventario. Incluye atributos primitivos y tipos
 * compuestos del dominio pero no depende de ningún framework.
 */
public class Semilla {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private String tipoSemilla;
    private double porcentajeGerminacion;
    private LocalDateTime fechaIngreso;
    private String proveedorNit;

    public Semilla() {
    }

    public Semilla(String codigo, String nombre, double precio, int stock,
                   String tipoSemilla, double porcentajeGerminacion,
                   LocalDateTime fechaIngreso, String proveedorNit) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.tipoSemilla = tipoSemilla;
        this.porcentajeGerminacion = porcentajeGerminacion;
        this.fechaIngreso = fechaIngreso;
        this.proveedorNit = proveedorNit;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getTipoSemilla() {
        return tipoSemilla;
    }

    public void setTipoSemilla(String tipoSemilla) {
        this.tipoSemilla = tipoSemilla;
    }

    public double getPorcentajeGerminacion() {
        return porcentajeGerminacion;
    }

    public void setPorcentajeGerminacion(double porcentajeGerminacion) {
        this.porcentajeGerminacion = porcentajeGerminacion;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getProveedorNit() {
        return proveedorNit;
    }

    public void setProveedorNit(String proveedorNit) {
        this.proveedorNit = proveedorNit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Semilla semilla = (Semilla) o;
        return Objects.equals(codigo, semilla.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}