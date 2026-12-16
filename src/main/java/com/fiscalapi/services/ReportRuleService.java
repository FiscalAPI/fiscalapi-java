package com.fiscalapi.services;

import com.fiscalapi.abstractions.IFiscalApiHttpClient;
import com.fiscalapi.abstractions.IReportRuleService;
import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.common.FiscalApiSettings;
import com.fiscalapi.models.reporting.ReportRule;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Implementa el servicio de reglas de reporte sobre el recurso "reportrules".
 *
 * <p>La API no pagina la lista y responde el id en el alta y un booleano en la edición y el borrado, por eso
 * el servicio no hereda el CRUD genérico.</p>
 */
public class ReportRuleService implements IReportRuleService {

    private final IFiscalApiHttpClient httpClient;
    private final FiscalApiSettings settings;
    private final String apiVersion;
    private final String resourcePath = "reportrules";

    /**
     * Crea un ReportRuleService con el path "reportrules" y la versión de API dada.
     *
     * @param httpClient Cliente HTTP utilizado para realizar las peticiones a la API
     * @param settings Configuración con los parámetros de conexión a la API
     */
    public ReportRuleService(IFiscalApiHttpClient httpClient, FiscalApiSettings settings) {
        this.httpClient = httpClient;
        this.settings = settings;
        this.apiVersion = settings.getApiVersion();
    }

    @Override
    public ApiResponse<List<ReportRule>> getList() {
        return httpClient.getList(buildEndpoint(null), ReportRule.class);
    }

    @Override
    public ApiResponse<ReportRule> getById(String id) {
        validateId(id);
        return httpClient.get(buildEndpoint(id), ReportRule.class);
    }

    @Override
    public ApiResponse<String> create(ReportRule rule) {
        validateRule(rule);
        return httpClient.post(buildEndpoint(null), rule, String.class);
    }

    @Override
    public ApiResponse<Boolean> update(String id, ReportRule rule) {
        validateId(id);
        validateRule(rule);
        rule.setId(id);
        return httpClient.put(buildEndpoint(id), rule, Boolean.class);
    }

    @Override
    public ApiResponse<Boolean> delete(String id) {
        validateId(id);
        return httpClient.delete(buildEndpoint(id));
    }

    private String buildEndpoint(String path) {
        String baseUrl = settings.getApiUrl();
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }

        StringBuilder fullUrl = new StringBuilder(baseUrl)
                .append("/api/")
                .append(apiVersion)
                .append("/")
                .append(resourcePath);

        if (path != null && !path.isEmpty()) {
            fullUrl.append("/").append(encodePathSegment(path));
        }

        return fullUrl.toString();
    }

    // Escapa el id para que un "/" o ".." no saque la petición del recurso; URLEncoder es de formularios, de ahí el "+".
    private static String encodePathSegment(String value) {
        try {
            return URLEncoder.encode(value, StandardCharsets.UTF_8.name()).replace("+", "%20");
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException("UTF-8 no está disponible", e);
        }
    }

    private void validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Se requiere el id de la regla de reporte");
        }
    }

    private void validateRule(ReportRule rule) {
        if (rule == null) {
            throw new IllegalArgumentException("No se acepta una regla de reporte nula");
        }
    }
}
