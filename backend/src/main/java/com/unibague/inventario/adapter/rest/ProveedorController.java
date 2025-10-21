package com.unibague.inventario.adapter.rest;

import com.unibague.inventario.adapter.dto.ProveedorRequest;
import com.unibague.inventario.adapter.dto.ProveedorResponse;
import com.unibague.inventario.adapter.mapper.ProveedorMapper;
import com.unibague.inventario.domain.model.Proveedor;
import com.unibague.inventario.domain.service.CreateProveedorService;
import com.unibague.inventario.domain.service.DeleteProveedorService;
import com.unibague.inventario.domain.service.GetProveedorService;
import com.unibague.inventario.domain.service.ListProveedoresService;
import com.unibague.inventario.domain.service.UpdateProveedorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/proveedores")
public class ProveedorController {

    private final CreateProveedorService createProveedor;
    private final GetProveedorService getProveedor;
    private final UpdateProveedorService updateProveedor;
    private final DeleteProveedorService deleteProveedor;
    private final ListProveedoresService listProveedores;

    public ProveedorController(CreateProveedorService createProveedor,
                               GetProveedorService getProveedor,
                               UpdateProveedorService updateProveedor,
                               DeleteProveedorService deleteProveedor,
                               ListProveedoresService listProveedores) {
        this.createProveedor = createProveedor;
        this.getProveedor = getProveedor;
        this.updateProveedor = updateProveedor;
        this.deleteProveedor = deleteProveedor;
        this.listProveedores = listProveedores;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ProveedorResponse> create(@Valid @RequestBody ProveedorRequest request) {
        Proveedor created = createProveedor.execute(ProveedorMapper.toDomain(request));
        ProveedorResponse body = ProveedorMapper.toResponse(created);
        return ResponseEntity.created(URI.create("/api/v1/proveedores/" + body.getNit())).body(body);
    }

    // READ by id (nit)
    @GetMapping("/{nit}")
    public ResponseEntity<ProveedorResponse> getByNit(@PathVariable String nit) {
        Proveedor p = getProveedor.byNit(nit);
        return ResponseEntity.ok(ProveedorMapper.toResponse(p));
    }

    // LIST / SEARCH (nombre / ciudad / activo)
    // Prioridad: si viene 'nombre', usamos nombre; si no, filtramos por ciudad/activo; si nada, listar todo
    @GetMapping
    public ResponseEntity<List<ProveedorResponse>> list(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String ciudad,
            @RequestParam(required = false) Boolean activo) {

        List<Proveedor> result;
        if (nombre != null && !nombre.isBlank()) {
            result = getProveedor.byNombre(nombre);
        } else if (ciudad != null || activo != null) {
            result = listProveedores.execute(ciudad, activo);
        } else {
            result = getProveedor.all();
        }
        return ResponseEntity.ok(result.stream().map(ProveedorMapper::toResponse).toList());
    }

    // UPDATE
    @PutMapping("/{nit}")
    public ResponseEntity<ProveedorResponse> update(@PathVariable String nit,
                                                    @Valid @RequestBody ProveedorRequest request) {
        Proveedor updated = updateProveedor.execute(nit, ProveedorMapper.toDomain(request));
        return ResponseEntity.ok(ProveedorMapper.toResponse(updated));
    }

    // DELETE
    @DeleteMapping("/{nit}")
    public ResponseEntity<Void> delete(@PathVariable String nit) {
        deleteProveedor.execute(nit);
        return ResponseEntity.noContent().build();
    }
}
