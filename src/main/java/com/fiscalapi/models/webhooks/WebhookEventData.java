package com.fiscalapi.models.webhooks;

import com.fiscalapi.common.SerializableDto;

/**
 * Datos de un {@link WebhookEvent}.
 */
public class WebhookEventData extends SerializableDto {

    private WebhookRelatedObject relatedObject;
    private String status;
    private String previousStatus;
    private String reason;
    private String creditType;

    /**
     * @return El recurso que cambió de estado
     */
    public WebhookRelatedObject getRelatedObject() {
        return relatedObject;
    }

    public void setRelatedObject(WebhookRelatedObject relatedObject) {
        this.relatedObject = relatedObject;
    }

    /**
     * @return Estado al que llegó el recurso, con los códigos públicos de la API v4 (factura {@code V}, {@code C},
     * {@code X}; solicitud de descarga {@code 1}, {@code 2}, {@code 3}, {@code -1}; regla de descarga {@code 1}..{@code 4},
     * {@code -1}); null si el tipo de evento no lo lleva
     */
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * @return Estado del que salió el recurso, con los mismos códigos que {@link #getStatus()}; null si no aplica
     */
    public String getPreviousStatus() {
        return previousStatus;
    }

    public void setPreviousStatus(String previousStatus) {
        this.previousStatus = previousStatus;
    }

    /**
     * @return El motivo del cambio; null en los demás eventos. En {@code invoice.cancellation_rejected}, por qué no
     * procedió la cancelación. En {@code usage_order.paid}, la vía del pago: {@code automaticCharge} o {@code checkout}.
     * En {@code billing_scheme.*}, por qué cambió el esquema: {@code accepted}, {@code restored}, {@code overdue},
     * {@code uncollectible} o {@code ended}
     */
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    /** @return Código del tipo de crédito ({@code stamp}, {@code validation}, {@code ticket}) en los eventos {@code credit_balance.*}; null en los demás */
    public String getCreditType() {
        return creditType;
    }

    public void setCreditType(String creditType) {
        this.creditType = creditType;
    }
}
