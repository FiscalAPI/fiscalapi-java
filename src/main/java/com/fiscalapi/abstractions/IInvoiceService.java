package com.fiscalapi.abstractions;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.common.PagedList;
import com.fiscalapi.models.invoicing.*;

public interface IInvoiceService extends IFiscalApiService<Invoice> {
    // Podríamos añadir métodos específicos

    /**
     * Lista las facturas del tenant con los filtros y el orden asignados (null o sin filtros: la lista de siempre,
     * primera página). GET /api/{apiVersion}/invoices
     *
     * @param filters Filtros de la consulta
     * @return ApiResponse con la página de facturas
     */
    ApiResponse<PagedList<Invoice>> getList(InvoiceListFilters filters);

    /**
     * Crea una factura con la llave de idempotencia de la petición. POST /api/{apiVersion}/invoices
     * Con idempotencyKey (hasta 64 caracteres ASCII visibles, sin espacios) se envía el header Idempotency-Key: repetir
     * la misma petición con la misma llave de idempotencia dentro de 24 horas devuelve la respuesta original; otra petición con la misma
     * llave de idempotencia responde 422, y una petición original todavía en proceso responde 409. Con null, el header no se envía.
     * Si un 500 dice que no se recibió a tiempo la confirmación del timbrado, repite la misma petición con la misma
     * llave cada minuto: responde 409 durante la verificación y después la factura, o la emite de nuevo si no se
     * timbró. No uses una llave nueva.
     * Un 422 también llega cuando el emisor va por id y la llave privada (.key) de su CSD guardado no tiene su
     * contraseña; hay que volver a cargar el certificado (.cer) y la llave privada (.key) con su contraseña y, si
     * enviaste una llave de idempotencia, reintentar con una nueva.
     *
     * @param model          Factura a crear
     * @param idempotencyKey Valor del header Idempotency-Key, o null para no enviarlo
     * @return ApiResponse con la factura creada
     */
    ApiResponse<Invoice> create(Invoice model, String idempotencyKey);

    //Cancelar una factura, por referencias o por valores.
    // Al cancelar por referencias (con id), un 422 también llega cuando la llave privada (.key) del CSD guardado del
    // emisor no tiene su contraseña; hay que volver a cargar el certificado (.cer) y la llave privada (.key) con su
    // contraseña.
    ApiResponse<InvoiceCancellationResponse> cancel(InvoiceCancellationRequest request);

    // Consultar la situación (status) de una factura.
    ApiResponse<InvoiceStatusResponse> status(InvoiceStatusRequest request);


    // Generar PDF de una factura por valores o por referencias.
    ApiResponse<PdfResponse> getPdf(PdfRequest request);


    // Envío de facturas por correo

    ApiResponse<Boolean> send (InvoiceEmailRequest request);

    // Obtener XML de factura por Id.

    ApiResponse<XmlResponse> getXml(String id);

    // etc.
}