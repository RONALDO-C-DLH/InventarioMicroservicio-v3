package com.unibague.inventario.adapter.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

/**
 * DTO de entrada para crear/actualizar Proveedor.
 * Se usa en los controladores con @Valid.
 */
public class ProveedorRequest {

    @NotBlank(message = "El NIT es obligatorio")
    private String nit;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La ciudad es obligatoria")
    private String ciudad;

    @NotBlank(message = "El teléfono es obligatorio")
    // Ejemplo simple: solo dígitos (ajústalo si necesitas otro formato)
    @Pattern(regexp = "^[0-9]+$", message = "El teléfono debe contener solo dígitos")
    private String telefono;

    /**
     * ISO-8601: yyyy-MM-ddTHH:mm:ss (ej: 2025-10-02T13:30:00)
     * Se validará en el servicio/controlador al parsear.
     */
    @NotBlank(message = "La fecha de registro es obligatoria (ISO-8601)")
    private String fechaRegistro;

    @NotNull(message = "El campo 'activo' es obligatorio")
    private Boolean activo;

    public ProveedorRequest() {}

    // getters y setters
    public String getNit() { return nit; }
    public void setNit(String nit) { this.nit = nit; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}
