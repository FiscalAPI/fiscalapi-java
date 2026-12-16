package com.fiscalapi;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.models.reporting.Report;
import com.fiscalapi.services.FiscalApiClient;
import com.fiscalapi.services.ReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** GET /api/v4/reports: los reportes que una regla puede usar, sin paginar. */
class ReportServiceTest {

    private static final String REPORTS_JSON = "{\"data\":[{\"description\":\"Reporte para facturas de ingreso.\","
            + "\"category\":\"System\",\"id\":\"SYS-REPORT-0001\",\"createdAt\":\"2024-08-10T15:46:30.373\","
            + "\"updatedAt\":null}],\"succeeded\":true,\"httpStatusCode\":200}";

    private FakeApi api;
    private ReportService reports;

    @BeforeEach
    void setUp() {
        api = new FakeApi();
        api.respondWith(REPORTS_JSON);
        reports = new ReportService(api.httpClient(), api.settings());
    }

    @Test
    void theClientExposesTheReportService() {
        FiscalApiClient client = FiscalApiClient.create(api.settings());

        assertTrue(client.getReportService() instanceof ReportService);
    }

    @Test
    void listGetsTheReportsWithTheirCategory() {
        ApiResponse<List<Report>> response = reports.getList();

        assertEquals("GET", api.requests().get(0).method);
        assertEquals(FakeApi.BASE_URL + "/api/v4/reports", api.requests().get(0).url);
        Report report = response.getData().get(0);
        assertEquals("SYS-REPORT-0001", report.getId());
        assertEquals("System", report.getCategory());
        assertEquals("Reporte para facturas de ingreso.", report.getDescription());
    }
}
