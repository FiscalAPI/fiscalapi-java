package com.fiscalapi;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fiscalapi.common.CatalogDto;
import com.fiscalapi.models.Person;
import com.fiscalapi.services.PersonService;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Esquema de cobro y plazo de pago de una persona: campos de solo lectura que llegan en la respuesta. Con el plazo
 * asignado llegan los dos campos; sin él, paymentTermId y paymentTerm quedan en null, y al crear una persona no viajan.
 */
class PersonBillingFieldsTest {

    private static final String PERSON_ID = "4b1c2d3e-0000-4000-8000-000000000003";

    private static final String PERSON_WITH_PAYMENT_TERM = ("{'data':{'id':'" + PERSON_ID + "','legalName':'Cliente de Prueba',"
            + "'email':'client@somewhere.com','userTypeId':'C','billingSchemeId':'PayAsYouGo',"
            + "'billingScheme':{'id':'PayAsYouGo','description':'Pago por uso',"
            + "'createdAt':'2026-12-01T10:00:00','updatedAt':'2026-12-01T10:00:00'},"
            + "'paymentTermId':'30','paymentTerm':{'id':'30','description':'30 días',"
            + "'createdAt':'2026-12-01T10:00:00','updatedAt':'2026-12-01T10:00:00'}},"
            + "'succeeded':true,'message':'','details':'','httpStatusCode':200}").replace('\'', '"');

    private static final String PERSON_WITHOUT_PAYMENT_TERM = ("{'data':{'id':'" + PERSON_ID + "','legalName':'Cliente de Prueba',"
            + "'email':'client@somewhere.com','userTypeId':'C','billingSchemeId':'Prepaid',"
            + "'billingScheme':{'id':'Prepaid','description':'Prepago',"
            + "'createdAt':'2026-12-01T10:00:00','updatedAt':'2026-12-01T10:00:00'}},"
            + "'succeeded':true,'message':'','details':'','httpStatusCode':200}").replace('\'', '"');

    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Test
    void getByIdWithPaymentTermDeserializesBillingSchemeAndPaymentTerm() {
        FakeApi api = new FakeApi();
        api.respondWith(PERSON_WITH_PAYMENT_TERM);
        PersonService persons = new PersonService(api.httpClient(), api.settings());

        Person person = persons.getById(PERSON_ID, false).getData();

        assertEquals("PayAsYouGo", person.getBillingSchemeId());
        assertEquals("PayAsYouGo", person.getBillingScheme().getId());
        assertEquals("Pago por uso", person.getBillingScheme().getDescription());
        assertEquals("30", person.getPaymentTermId());
        assertEquals("30", person.getPaymentTerm().getId());
        assertEquals("30 días", person.getPaymentTerm().getDescription());
    }

    @Test
    void getByIdWithoutPaymentTermLeavesPaymentTermFieldsNull() {
        FakeApi api = new FakeApi();
        api.respondWith(PERSON_WITHOUT_PAYMENT_TERM);
        PersonService persons = new PersonService(api.httpClient(), api.settings());

        Person person = persons.getById(PERSON_ID, false).getData();

        assertEquals("Prepaid", person.getBillingSchemeId());
        assertNull(person.getPaymentTermId());
        assertNull(person.getPaymentTerm());
    }

    @Test
    void createNeverSendsBillingSchemeOrPaymentTerm() throws IOException {
        FakeApi api = new FakeApi();
        api.respondWith(PERSON_WITH_PAYMENT_TERM);
        PersonService persons = new PersonService(api.httpClient(), api.settings());
        Person person = new Person();
        person.setLegalName("Cliente de Prueba");
        person.setEmail("client@somewhere.com");
        person.setBillingSchemeId("PayAsYouGo");
        person.setBillingScheme(new CatalogDto());
        person.setPaymentTermId("30");
        person.setPaymentTerm(new CatalogDto());

        persons.create(person);

        assertEquals(1, api.requests().size());
        JsonNode body = MAPPER.readTree(api.requests().get(0).body);
        assertEquals("Cliente de Prueba", body.get("legalName").asText());
        assertFalse(body.has("billingSchemeId"));
        assertFalse(body.has("billingScheme"));
        assertFalse(body.has("paymentTermId"));
        assertFalse(body.has("paymentTerm"));
    }
}
