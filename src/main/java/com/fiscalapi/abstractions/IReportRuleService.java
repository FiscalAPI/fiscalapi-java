package com.fiscalapi.abstractions;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.models.reporting.ReportRule;

import java.util.List;

/**
 * Reglas de reporte: el logo, los colores y los reportes del PDF de los CFDI de un RFC emisor o de toda la cuenta.
 */
public interface IReportRuleService {

    /**
     * Lista todas las reglas de reporte de la cuenta, sin paginar.
     * GET /api/{apiVersion}/reportrules
     *
     * @return ApiResponse con la lista de reglas
     */
    ApiResponse<List<ReportRule>> getList();

    /**
     * Obtiene una regla de reporte por su id.
     * GET /api/{apiVersion}/reportrules/{id}
     *
     * @param id Id de la regla
     * @return ApiResponse con la regla
     */
    ApiResponse<ReportRule> getById(String id);

    /**
     * Crea una regla de reporte. Con tin, la regla aplica a los CFDI de ese emisor; sin tin, es la regla general de la cuenta.
     * POST /api/{apiVersion}/reportrules
     *
     * @param rule Regla con base64Logo, bandColor y fontColor obligatorios
     * @return ApiResponse con el id de la regla creada
     */
    ApiResponse<String> create(ReportRule rule);

    /**
     * Reemplaza el RFC, el logo, los colores y los cinco reportes de una regla. El id del cuerpo se iguala al de la ruta.
     * PUT /api/{apiVersion}/reportrules/{id}
     *
     * @param id Id de la regla a actualizar
     * @param rule Regla con todos sus campos obligatorios, incluidos los cinco ids de reporte
     * @return ApiResponse con true si la regla se actualizó
     */
    ApiResponse<Boolean> update(String id, ReportRule rule);

    /**
     * Elimina una regla de reporte de forma definitiva.
     * DELETE /api/{apiVersion}/reportrules/{id}
     *
     * @param id Id de la regla
     * @return ApiResponse con true si la regla se eliminó
     */
    ApiResponse<Boolean> delete(String id);
}
