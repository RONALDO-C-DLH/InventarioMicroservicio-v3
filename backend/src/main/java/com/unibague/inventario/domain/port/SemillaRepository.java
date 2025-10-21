package com.unibague.inventario.domain.port;

import com.unibague.inventario.domain.model.Semilla;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de persistencia para la entidad {@link Semilla}. Define las
 * operaciones que debe soportar cualquier implementación de repositorio,
 * independientemente de la tecnología de almacenamiento. Las implementaciones
 * pueden variar (en memoria, bases de datos, etc.) pero deben cumplir con
 * estas firmas. Este puerto se ubica en la capa de dominio.
 */
public interface SemillaRepository {

    /**
     * Persiste una nueva semilla. Si ya existe una semilla con el mismo código
     * se debe rechazar lanzando una excepción de dominio.
     *
     * @param semilla la semilla a guardar
     */
    void save(Semilla semilla);

    /**
     * Comprueba si existe una semilla con el código dado.
     *
     * @param codigo código de la semilla
     * @return true si existe, false en caso contrario
     */
    boolean existsByCodigo(String codigo);

    /**
     * Obtiene una semilla por su código.
     *
     * @param codigo código a buscar
     * @return un Optional con la semilla encontrada o vacío si no existe
     */
    Optional<Semilla> findByCodigo(String codigo);

    /**
     * Actualiza los datos de una semilla existente. Si la semilla no existe se debe
     * lanzar una excepción.
     *
     * @param semilla la semilla actualizada
     */
    void update(Semilla semilla);

    /**
     * Elimina una semilla por su código.
     *
     * @param codigo código de la semilla a eliminar
     */
    void deleteByCodigo(String codigo);

    /**
     * Devuelve todas las semillas registradas.
     *
     * @return lista de semillas
     */
    List<Semilla> findAll();

    /**
     * Devuelve una lista de semillas filtradas según los parámetros proporcionados.
     * Cualquier parámetro puede ser null para indicar que no debe aplicarse el
     * filtro correspondiente.
     *
     * @param tipoSemilla filtro por tipo de semilla (opcional)
     * @param germinacionMin filtro por porcentaje de germinación mínimo (opcional)
     * @param fechaDesde filtro por fecha de ingreso mínima, inclusive (opcional)
     * @param fechaHasta filtro por fecha de ingreso máxima, inclusive (opcional)
     * @return lista de semillas que cumplen los criterios
     */
    List<Semilla> findByFilter(String tipoSemilla, Double germinacionMin,
                               LocalDateTime fechaDesde, LocalDateTime fechaHasta);
}