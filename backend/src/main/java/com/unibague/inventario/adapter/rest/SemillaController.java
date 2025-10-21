package com.unibague.inventario.adapter.rest;

import com.unibague.inventario.adapter.dto.SemillaRequest;
import com.unibague.inventario.adapter.dto.SemillaResponse;
import com.unibague.inventario.adapter.mapper.SemillaMapper;
import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.service.CreateSemillaService;
import com.unibague.inventario.domain.service.DeleteSemillaService;
import com.unibague.inventario.domain.service.GetSemillaService;
import com.unibague.inventario.domain.service.ListSemillasService;
import com.unibague.inventario.domain.service.UpdateSemillaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/semillas")
public class SemillaController {

    private final CreateSemillaService createSemillaService;
    private final GetSemillaService getSemillaService;
    private final UpdateSemillaService updateSemillaService;
    private final DeleteSemillaService deleteSemillaService;
    private final ListSemillasService listSemillasService;

    public SemillaController(CreateSemillaService createSemillaService,
                             GetSemillaService getSemillaService,
                             UpdateSemillaService updateSemillaService,
                             DeleteSemillaService deleteSemillaService,
                             ListSemillasService listSemillasService) {
        this.createSemillaService = createSemillaService;
        this.getSemillaService = getSemillaService;
        this.updateSemillaService = updateSemillaService;
        this.deleteSemillaService = deleteSemillaService;
        this.listSemillasService = listSemillasService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<SemillaResponse> create(@Valid @RequestBody SemillaRequest request) {
        Semilla created = createSemillaService.execute(SemillaMapper.toDomain(request));
        SemillaResponse body = SemillaMapper.toResponse(created);
        return ResponseEntity.created(URI.create("/api/v1/semillas/" + body.getCodigo())).body(body);
    }

    // READ by id (codigo)
    @GetMapping("/{codigo}")
    public ResponseEntity<SemillaResponse> getByCodigo(@PathVariable String codigo) {
        Semilla s = getSemillaService.byCodigo(codigo);
        return ResponseEntity.ok(SemillaMapper.toResponse(s));
    }

    // LIST / SEARCH (tipo, germinacionMin, desde, hasta)
    @GetMapping
    public ResponseEntity<List<SemillaResponse>> list(
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) Double germinacionMin,
            @RequestParam(required = false) String desde,
            @RequestParam(required = false) String hasta) {

        LocalDateTime d = null, h = null;
        if (desde != null && !desde.isBlank()) {
            d = LocalDateTime.parse(desde);
        }
        if (hasta != null && !hasta.isBlank()) {
            h = LocalDateTime.parse(hasta);
        }
        List<Semilla> result = listSemillasService.execute(tipo, germinacionMin, d, h);
        return ResponseEntity.ok(result.stream().map(SemillaMapper::toResponse).toList());
    }

    // UPDATE (⚠️ aquí está el cambio: se pasa "codigo" y "semilla")
    @PutMapping("/{codigo}")
    public ResponseEntity<SemillaResponse> update(@PathVariable String codigo,
                                                  @Valid @RequestBody SemillaRequest request) {
        Semilla semilla = SemillaMapper.toDomain(request);
        Semilla updated = updateSemillaService.execute(codigo, semilla);
        return ResponseEntity.ok(SemillaMapper.toResponse(updated));
    }

    // DELETE
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> delete(@PathVariable String codigo) {
        deleteSemillaService.execute(codigo);
        return ResponseEntity.noContent().build();
    }
}
