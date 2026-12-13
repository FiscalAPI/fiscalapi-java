package com.fiscalapi;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.models.invoicing.Invoice;
import com.fiscalapi.models.invoicing.InvoiceItem;
import com.fiscalapi.models.invoicing.ItemTax;
import com.fiscalapi.models.invoicing.localTaxes.LocalTax;
import com.fiscalapi.services.InvoiceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Importes de solo lectura de la factura: el importe de cada concepto, la base y el importe de cada impuesto del
 * concepto, los totales de impuestos trasladados y retenidos (con su desglose federal y local) y los impuestos locales
 * timbrados. La fixture es la respuesta real de GET /api/v4/invoices/{id}?details=true (envoltura incluida), capturada
 * del back con una factura de ingreso con IVA trasladado, IVA retenido e impuestos locales.
 */
class InvoiceDetailAmountsTest {

    private static final String INVOICE_ID = "6f24aa46-32cc-4a1b-ad07-3e49be8609f8";

    private FakeApi api;
    private InvoiceService invoices;

    @BeforeEach
    void setUp() {
        api = new FakeApi();
        invoices = new InvoiceService(api.httpClient(), api.settings());
    }

    private static void assertDecimal(String expected, BigDecimal actual) {
        assertEquals(0, new BigDecimal(expected).compareTo(actual), () -> "se esperaba " + expected + " y llegó " + actual);
    }

    private Invoice readInvoice() {
        api.respondWith(FakeApi.readFixture("invoice-detail-amounts.json"));
        ApiResponse<Invoice> response = invoices.getById(INVOICE_ID, true);
        return response.getData();
    }

    @Test
    void theInvoiceReadsItsTaxTotals() {
        Invoice invoice = readInvoice();

        assertDecimal("6893.320000", invoice.getTotalTransferredTaxes());
        assertDecimal("822.470000", invoice.getTotalWithheldTaxes());
        assertDecimal("6893.320000", invoice.getTotalFederalTransferredTaxes());
        assertDecimal("800.470000", invoice.getTotalFederalWithheldTaxes());
        assertDecimal("0.00", invoice.getTotalLocalTransferredTaxes());
        assertDecimal("22.00", invoice.getTotalLocalWithheldTaxes());
    }

    @Test
    void theInvoiceReadsItsStampedLocalTaxes() {
        List<LocalTax> localTaxes = readInvoice().getLocalTaxes();

        assertEquals(2, localTaxes.size());
        assertEquals("CEDULAR", localTaxes.get(0).getTaxName());
        assertDecimal("3.00", localTaxes.get(0).getTaxRate());
        assertDecimal("6.00", localTaxes.get(0).getTaxAmount());
        assertEquals("R", localTaxes.get(0).getTaxFlagCode());
        assertEquals("ISH", localTaxes.get(1).getTaxName());
        assertDecimal("8.00", localTaxes.get(1).getTaxRate());
        assertDecimal("16.00", localTaxes.get(1).getTaxAmount());
        assertEquals("R", localTaxes.get(1).getTaxFlagCode());
    }

    @Test
    void eachItemReadsItsAmountAndTheBaseAndAmountOfEachTax() {
        List<InvoiceItem> items = readInvoice().getItems();

        assertEquals(3, items.size());
        assertDecimal("34083.625000", items.get(0).getAmount());
        assertTax(items.get(0).getItemTaxes().get(0), "33827.775000", "0.160000", "T", "5412.444000");
        assertDecimal("2006.800000", items.get(1).getAmount());
        assertTax(items.get(1).getItemTaxes().get(0), "1750.950000", "0.160000", "T", "280.152000");
        assertDecimal("7504.500000", items.get(2).getAmount());
        assertEquals(2, items.get(2).getItemTaxes().size());
        assertTax(items.get(2).getItemTaxes().get(0), "7504.500000", "0.160000", "T", "1200.720000");
        assertTax(items.get(2).getItemTaxes().get(1), "7504.500000", "0.106666", "R", "800.474997");
    }

    private static void assertTax(ItemTax tax, String base, String taxRate, String taxFlagCode, String amount) {
        assertEquals("002", tax.getTaxCode());
        assertEquals("Tasa", tax.getTaxTypeCode());
        assertDecimal(base, tax.getBase());
        assertDecimal(taxRate, tax.getTaxRate());
        assertEquals(taxFlagCode, tax.getTaxFlagCode());
        assertDecimal(amount, tax.getAmount());
    }

    @Test
    void creatingAnInvoiceDoesNotSendTheReadOnlyAmounts() {
        api.respondWith(FakeApi.readFixture("invoice-detail-amounts.json"), 200);
        ItemTax tax = new ItemTax();
        tax.setTaxCode("002");
        tax.setTaxTypeCode("Tasa");
        tax.setTaxRate(new BigDecimal("0.160000"));
        tax.setTaxFlagCode("T");
        InvoiceItem item = new InvoiceItem();
        item.setItemCode("01010101");
        item.setQuantity(new BigDecimal("1.000000"));
        item.setUnitPrice(new BigDecimal("100.000000"));
        item.setTaxObjectCode("02");
        item.setItemTaxes(Collections.singletonList(tax));
        Invoice invoice = new Invoice();
        invoice.setTypeCode("I");
        invoice.setItems(Collections.singletonList(item));

        invoices.create(invoice);

        String body = api.requests().get(0).body;
        for (String readOnlyKey : new String[] {"\"amount\"", "\"totalTransferredTaxes\"", "\"totalWithheldTaxes\"",
                "\"totalFederalTransferredTaxes\"", "\"totalFederalWithheldTaxes\"", "\"totalLocalTransferredTaxes\"",
                "\"totalLocalWithheldTaxes\"", "\"localTaxes\""}) {
            assertFalse(body.contains(readOnlyKey), () -> readOnlyKey + " viajó en el cuerpo: " + body);
        }
    }
}
