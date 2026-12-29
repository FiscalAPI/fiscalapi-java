package com.fiscalapi;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fiscalapi.models.invoicing.Complement;
import com.fiscalapi.models.invoicing.Invoice;
import com.fiscalapi.models.invoicing.paymentComplement.InvoicePayment;
import com.fiscalapi.services.InvoiceService;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Datos del comprobante SPEI y tipo de cambio en InvoicePayment: viajan tal cual cuando se asignan y no viajan cuando
 * faltan. Los mismos escenarios viven en los SDK de .NET, Node.js, Python y PHP.
 */
class PaymentSpeiFieldsTest {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private static InvoicePayment payment() {
        InvoicePayment payment = new InvoicePayment();
        payment.setPaymentDate(LocalDateTime.of(2026, 12, 28, 10, 0, 0));
        payment.setPaymentFormCode("03");
        payment.setCurrencyCode("MXN");
        payment.setAmount(new BigDecimal("100.00"));
        payment.setPaidInvoices(Collections.emptyList());
        return payment;
    }

    private static JsonNode sent(InvoicePayment payment) throws IOException {
        FakeApi api = new FakeApi();
        api.respondWith("{\"data\":{\"id\":\"9c1d2e3f-0000-4000-8000-0000000000a1\"},\"succeeded\":true,"
                + "\"message\":\"\",\"details\":\"\",\"httpStatusCode\":200}");
        Complement complement = new Complement();
        complement.setPayment(payment);
        Invoice invoice = new Invoice();
        invoice.setTypeCode("P");
        invoice.setComplement(complement);

        new InvoiceService(api.httpClient(), api.settings()).create(invoice);

        return MAPPER.readTree(api.requests().get(0).body).get("complement").get("payment");
    }

    @Test
    void speiFieldsAreSentAsIs() throws IOException {
        InvoicePayment payment = payment();
        payment.setPaymentTypeCode("01");
        payment.setBase64PaymentCertificate("Y2VydGlmaWNhZG8=");
        payment.setPaymentOriginalString("||1|28122026|28122026|");
        payment.setSignatureValue("c2VsbG8=");

        JsonNode sent = sent(payment);

        assertEquals("01", sent.get("paymentTypeCode").asText());
        assertEquals("Y2VydGlmaWNhZG8=", sent.get("base64PaymentCertificate").asText());
        assertEquals("||1|28122026|28122026|", sent.get("paymentOriginalString").asText());
        assertEquals("c2VsbG8=", sent.get("signatureValue").asText());
    }

    @Test
    void missingOptionalFieldsDoNotTravel() throws IOException {
        JsonNode sent = sent(payment());

        assertFalse(sent.has("exchangeRate"));
        assertFalse(sent.has("paymentTypeCode"));
        assertFalse(sent.has("base64PaymentCertificate"));
        assertFalse(sent.has("paymentOriginalString"));
        assertFalse(sent.has("signatureValue"));
    }
}
