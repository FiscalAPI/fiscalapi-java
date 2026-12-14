package com.fiscalapi.abstractions;

import com.fiscalapi.common.ApiResponse;
import com.fiscalapi.models.invoicing.FileResponse;
import com.fiscalapi.models.manifests.SignManifestRequest;

/**
 * Firma de la carta manifiesto con la FIEL (e.firma) del contribuyente.
 */
public interface IManifestService {

    /**
     * Firma la carta manifiesto y devuelve el PDF resultante.
     * POST /api/{apiVersion}/manifests
     *
     * <p>La credencial debe ser una FIEL vigente y el RFC del certificado debe corresponder a
     * una persona del tenant; ambas reglas las resuelve la API. Al firmar, la persona queda con
     * el estatus de manifiesto en {@code Signed}.</p>
     *
     * @param requestModel Certificado y llave privada de la FIEL en base64, más la contraseña
     * @return ApiResponse con el PDF de la carta manifiesto firmada
     */
    ApiResponse<FileResponse> sign(SignManifestRequest requestModel);

    /**
     * Firma la carta manifiesto con la llave de idempotencia de la petición y devuelve el PDF resultante.
     * POST /api/{apiVersion}/manifests
     *
     * <p>Con idempotencyKey (de 1 a 64 caracteres ASCII visibles, sin espacios) se envía el header Idempotency-Key:
     * repetir la misma petición con la misma llave de idempotencia dentro de 24 horas devuelve la respuesta original con
     * el header Idempotent-Replayed: true, sin firmar otra vez, también si fue un 404, un 409 o un 502; otra petición
     * con la misma llave de idempotencia responde 422, y una petición original todavía en proceso responde 409. Para
     * reenviar después de un error, usa una llave nueva. Con null, el header no se envía.</p>
     *
     * @param requestModel   Certificado y llave privada de la FIEL en base64, más la contraseña
     * @param idempotencyKey Valor del header Idempotency-Key, o null para no enviarlo
     * @return ApiResponse con el PDF de la carta manifiesto firmada
     */
    ApiResponse<FileResponse> sign(SignManifestRequest requestModel, String idempotencyKey);
}
