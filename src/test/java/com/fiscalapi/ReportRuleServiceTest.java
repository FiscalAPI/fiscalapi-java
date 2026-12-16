package com.fiscalapi;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.models.reporting.ReportRule;
import com.fiscalapi.services.FiscalApiClient;
import com.fiscalapi.services.ReportRuleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** /api/v4/reportrules: listado sin paginar, lectura por id, alta (devuelve el id), edición y baja (devuelven bool). */
class ReportRuleServiceTest {

    private static final String RULE_ID = "38b64b6d-1066-4db6-a08e-1e268cbf49c1";
    private static final String RULE_JSON = "{\"tin\":\"EKU9003173C9\",\"bandColor\":\"#E01B84\","
            + "\"fontColor\":\"#FFFFFF\",\"incomeReportId\":\"SYS-REPORT-0001\","
            + "\"creditNoteReportId\":\"SYS-REPORT-0002\",\"paymentReportId\":\"SYS-REPORT-0003\","
            + "\"payrollReportId\":\"SYS-REPORT-0004\",\"transportationReportId\":\"SYS-REPORT-0005\","
            + "\"base64Logo\":\"iVBORw0KGgo=\",\"tenantId\":\"3f1c2a7e-5b4d-4e6f-9a8b-0c1d2e3f4a5b\","
            + "\"id\":\"" + RULE_ID + "\",\"createdAt\":\"2026-12-15T23:51:38.219\",\"updatedAt\":null}";

    private FakeApi api;
    private ReportRuleService rules;

    @BeforeEach
    void setUp() {
        api = new FakeApi();
        rules = new ReportRuleService(api.httpClient(), api.settings());
    }

    @Test
    void theClientExposesTheReportRuleService() {
        FiscalApiClient client = FiscalApiClient.create(api.settings());

        assertTrue(client.getReportRuleService() instanceof ReportRuleService);
    }

    @Test
    void listGetsTheUnpagedCollectionOfRules() {
        api.respondWith("{\"data\":[" + RULE_JSON + "],\"succeeded\":true,\"httpStatusCode\":200}");

        ApiResponse<List<ReportRule>> response = rules.getList();

        assertEquals("GET", api.requests().get(0).method);
        assertEquals(FakeApi.BASE_URL + "/api/v4/reportrules", api.requests().get(0).url);
        assertEquals(1, response.getData().size());
        assertEquals(RULE_ID, response.getData().get(0).getId());
        assertEquals("EKU9003173C9", response.getData().get(0).getTin());
        assertEquals("SYS-REPORT-0005", response.getData().get(0).getTransportationReportId());
    }

    @Test
    void getByIdReadsTheRuleWithItsTenantAndColors() {
        api.respondWith("{\"data\":" + RULE_JSON + ",\"succeeded\":true,\"httpStatusCode\":200}");

        ApiResponse<ReportRule> response = rules.getById(RULE_ID);

        assertEquals(FakeApi.BASE_URL + "/api/v4/reportrules/" + RULE_ID, api.requests().get(0).url);
        assertEquals("#E01B84", response.getData().getBandColor());
        assertEquals("#FFFFFF", response.getData().getFontColor());
        assertEquals("3f1c2a7e-5b4d-4e6f-9a8b-0c1d2e3f4a5b", response.getData().getTenantId());
    }

    @Test
    void createPostsTheRuleAndReturnsTheNewId() {
        api.respondWith("{\"data\":\"" + RULE_ID + "\",\"succeeded\":true,\"httpStatusCode\":200}");
        ReportRule rule = newRule();

        ApiResponse<String> response = rules.create(rule);

        FakeApi.RecordedRequest request = api.requests().get(0);
        assertEquals("POST", request.method);
        assertEquals(FakeApi.BASE_URL + "/api/v4/reportrules", request.url);
        assertTrue(request.body.contains("\"base64Logo\""));
        assertTrue(request.body.contains("\"bandColor\":\"#E01B84\""));
        assertFalse(request.body.contains("\"tenantId\""));
        assertFalse(request.body.contains("\"userId\""));
        assertEquals(RULE_ID, response.getData());
    }

    @Test
    void updatePutsTheRuleToItsPathWithTheSameId() {
        api.respondWith("{\"data\":true,\"succeeded\":true,\"httpStatusCode\":200}");
        ReportRule rule = newRule();

        ApiResponse<Boolean> response = rules.update(RULE_ID, rule);

        FakeApi.RecordedRequest request = api.requests().get(0);
        assertEquals("PUT", request.method);
        assertEquals(FakeApi.BASE_URL + "/api/v4/reportrules/" + RULE_ID, request.url);
        assertTrue(request.body.contains("\"id\":\"" + RULE_ID + "\""));
        assertEquals(Boolean.TRUE, response.getData());
    }

    @Test
    void deleteSendsADeleteToTheRuleAndReturnsItsResult() {
        api.respondWith("{\"data\":true,\"succeeded\":true,\"httpStatusCode\":200}");

        ApiResponse<Boolean> response = rules.delete(RULE_ID);

        assertEquals("DELETE", api.requests().get(0).method);
        assertEquals(FakeApi.BASE_URL + "/api/v4/reportrules/" + RULE_ID, api.requests().get(0).url);
        assertEquals(Boolean.TRUE, response.getData());
    }

    @Test
    void getByIdAndDeleteEscapeTheIdSoItCannotLeaveTheRulesPath() {
        String escapedUrl = FakeApi.BASE_URL + "/api/v4/reportrules/..%2Fapikeys%2Fabc";
        api.respondWith("{\"data\":" + RULE_JSON + ",\"succeeded\":true,\"httpStatusCode\":200}");
        rules.getById("../apikeys/abc");
        api.respondWith("{\"data\":true,\"succeeded\":true,\"httpStatusCode\":200}");
        rules.delete("../apikeys/abc");

        assertEquals(2, api.requests().size());
        assertEquals(escapedUrl, api.requests().get(0).url);
        assertEquals(escapedUrl, api.requests().get(1).url);
    }

    @Test
    void anEmptyIdIsRejectedBeforeAnyRequest() {
        assertThrows(IllegalArgumentException.class, () -> rules.getById(" "));
        assertThrows(IllegalArgumentException.class, () -> rules.delete(null));
        assertEquals(0, api.requests().size());
    }

    @Test
    void aNullRuleIsRejectedBeforeAnyRequest() {
        assertThrows(IllegalArgumentException.class, () -> rules.create(null));
        assertThrows(IllegalArgumentException.class, () -> rules.update(RULE_ID, null));
        assertEquals(0, api.requests().size());
    }

    private static ReportRule newRule() {
        ReportRule rule = new ReportRule();
        rule.setTin("EKU9003173C9");
        rule.setBase64Logo("iVBORw0KGgo=");
        rule.setBandColor("#E01B84");
        rule.setFontColor("#FFFFFF");
        return rule;
    }
}
