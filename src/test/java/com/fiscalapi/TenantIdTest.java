package com.fiscalapi;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.models.Product;
import com.fiscalapi.models.ProductTax;
import com.fiscalapi.models.StampTransaction;
import com.fiscalapi.models.downloading.DownloadRequest;
import com.fiscalapi.models.downloading.DownloadRule;
import com.fiscalapi.models.invoicing.Invoice;
import com.fiscalapi.services.DownloadRequestService;
import com.fiscalapi.services.DownloadRuleService;
import com.fiscalapi.services.InvoiceService;
import com.fiscalapi.services.ProductService;
import com.fiscalapi.services.StampService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * tenantId (solo lectura) en factura, producto, impuesto de producto, regla y solicitud de descarga, y en las personas
 * de una transacción de timbres (fromPerson/toPerson): el tenant al que pertenece la fila. Las fixtures son las respuestas reales del API (envoltura incluida), capturadas del back.
 */
class TenantIdTest {

    private static final String TENANT_ID = "rl-test-be017-tenant0000000000000000";
    private static final String ROOT_TENANT_ID = "1";

    private FakeApi api;

    @BeforeEach
    void setUp() {
        api = new FakeApi();
    }

    @Test
    void theInvoiceReadsItsTenantId() {
        api.respondWith(FakeApi.readFixture("invoice-tenant-id.json"));

        ApiResponse<Invoice> response = new InvoiceService(api.httpClient(), api.settings())
                .getById("rl-test-be22-invoice0000000000000000", true);

        assertEquals(TENANT_ID, response.getData().getTenantId());
    }

    @Test
    void theProductAndEachProductTaxReadTheirTenantId() {
        api.respondWith(FakeApi.readFixture("product-tenant-id.json"));

        ApiResponse<Product> response = new ProductService(api.httpClient(), api.settings())
                .getById("rl-test-be22-product0000000000000000", false);

        List<String> taxTenants = response.getData().getProductTaxes().stream()
                .map(ProductTax::getTenantId)
                .collect(Collectors.toList());
        assertEquals(TENANT_ID, response.getData().getTenantId());
        assertEquals(Collections.singletonList(TENANT_ID), taxTenants);
    }

    @Test
    void theDownloadRuleReadsItsTenantId() {
        api.respondWith(FakeApi.readFixture("download-rule-tenant-id.json"));

        ApiResponse<DownloadRule> response = new DownloadRuleService(api.httpClient(), api.settings())
                .getById("rl-test-be22-downloadrule00000000000", false);

        assertEquals(TENANT_ID, response.getData().getTenantId());
    }

    @Test
    void theDownloadRequestReadsItsTenantId() {
        api.respondWith(FakeApi.readFixture("download-request-tenant-id.json"));

        ApiResponse<DownloadRequest> response = new DownloadRequestService(api.httpClient(), api.settings())
                .getById("rl-test-be22-downloadrequest00000000", false);

        assertEquals(TENANT_ID, response.getData().getTenantId());
    }

    @Test
    void thePeopleOfAStampTransactionReadTheirTenantId() {
        api.respondWith(FakeApi.readFixture("stamp-transaction-tenant-id.json"));

        ApiResponse<StampTransaction> response = new StampService(api.httpClient(), api.settings())
                .getById("rl-test-be22-stamptransaction0000000", false);

        assertEquals(ROOT_TENANT_ID, response.getData().getFromPerson().getTenantId());
        assertEquals(TENANT_ID, response.getData().getToPerson().getTenantId());
    }
}
