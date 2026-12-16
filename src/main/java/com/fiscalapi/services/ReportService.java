package com.fiscalapi.services;

import com.fiscalapi.abstractions.IFiscalApiHttpClient;
import com.fiscalapi.abstractions.IReportService;
import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.common.FiscalApiSettings;
import com.fiscalapi.models.reporting.Report;

import java.util.List;

/**
 * Implementa el servicio de reportes sobre el recurso "reports". Es de solo lectura.
 */
public class ReportService implements IReportService {

    private final IFiscalApiHttpClient httpClient;
    private final FiscalApiSettings settings;
    private final String apiVersion;
    private final String resourcePath = "reports";

    /**
     * Crea un ReportService con el path "reports" y la versión de API dada.
     *
     * @param httpClient Cliente HTTP utilizado para realizar las peticiones a la API
     * @param settings Configuración con los parámetros de conexión a la API
     */
    public ReportService(IFiscalApiHttpClient httpClient, FiscalApiSettings settings) {
        this.httpClient = httpClient;
        this.settings = settings;
        this.apiVersion = settings.getApiVersion();
    }

    @Override
    public ApiResponse<List<Report>> getList() {
        return httpClient.getList(buildEndpoint(), Report.class);
    }

    private String buildEndpoint() {
        String baseUrl = settings.getApiUrl();
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }
        return baseUrl + "/api/" + apiVersion + "/" + resourcePath;
    }
}
