package com.fiscalapi;

import static org.junit.jupiter.api.Assertions.assertFalse;

import com.fiscalapi.models.invoicing.Invoice;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** Los pagos solo viajan en complement.payment: la API no lee payments en la raíz de la factura. */
class InvoicePaymentsOnlyInComplementTest {

    @Test
    void theInvoiceHasNoRootPayments() {
        assertFalse(Arrays.stream(Invoice.class.getMethods()).anyMatch(method -> method.getName().endsWith("etPayments")));
    }
}
