package com.fiscalapi.abstractions;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.models.reporting.Report;

import java.util.List;

/**
 * Reportes disponibles para los campos *ReportId de las reglas de reporte.
 */
public interface IReportService {

    /**
     * Lista los reportes que puede usar una regla de reporte: primero los del sistema y después los del tenant.
     * GET /api/{apiVersion}/reports
     *
     * @return ApiResponse con la lista de reportes
     */
    ApiResponse<List<Report>> getList();
}
