package com.fiscalapi.models.webhooks;

/**
 * Tipos de evento de webhook, como llegan en {@link WebhookEvent#getType()}. Los de un cambio de estado nombran el estado
 * al que llegó el recurso. Son una ayuda para comparar: el catálogo puede crecer y un tipo desconocido se ignora. Los
 * {@code usage_order.*} y {@code billing_scheme.*} son de selección explícita: un webhook con {@code *} no los recibe; hay
 * que listarlos en sus eventos.
 */
public final class WebhookEventTypes {

    /** La factura pasó de vigente a cancelación en proceso ({@code V} → {@code C}). */
    public static final String INVOICE_CANCELLATION_REQUESTED = "invoice.cancellation_requested";

    /** La cancelación en proceso terminó y la factura quedó cancelada ({@code C} → {@code X}). */
    public static final String INVOICE_CANCELED = "invoice.canceled";

    /** La cancelación en proceso se rechazó y la factura volvió a vigente ({@code C} → {@code V}). */
    public static final String INVOICE_CANCELLATION_REJECTED = "invoice.cancellation_rejected";

    /** Fiscalapi confirmó el timbrado de una factura cuya respuesta pudo no llegar; la factura está vigente (→ {@code V}). */
    public static final String INVOICE_RECOVERED = "invoice.recovered";

    /** La solicitud de descarga masiva terminó con éxito (→ {@code 3}). */
    public static final String DOWNLOAD_REQUEST_COMPLETED = "download_request.completed";

    /**
     * La solicitud de descarga masiva se abandonó (→ {@code -1}). No implica un error: el motivo está en la solicitud
     * ({@code getDownloadRequestService().getById(id, false)}).
     */
    public static final String DOWNLOAD_REQUEST_ABANDONED = "download_request.abandoned";

    /** La regla de descarga masiva quedó suspendida ({@code 2} → {@code 4}). */
    public static final String DOWNLOAD_RULE_SUSPENDED = "download_rule.suspended";

    /**
     * Prueba de un webhook: no se suscribe; llega solo al pulsar "Enviar prueba"
     * ({@code POST /api/v4/webhooks/{id}/test}), y solo a ese webhook. Su {@link WebhookEventData#getRelatedObject()}
     * es el webhook mismo (tipo {@code webhook}, url {@code /api/v4/webhooks/{id}}), sin persona ni estados.
     */
    public static final String WEBHOOK_TEST = "webhook.test";

    /** El saldo de un tipo de crédito bajó al nivel {@code low}; el tipo está en {@link WebhookEventData#getCreditType()}. */
    public static final String CREDIT_BALANCE_LOW = "credit_balance.low";

    /** El saldo de un tipo de crédito llegó al nivel {@code critical}; el tipo está en {@link WebhookEventData#getCreditType()}. */
    public static final String CREDIT_BALANCE_CRITICAL = "credit_balance.critical";

    /** El saldo de un tipo de crédito se agotó ({@code depleted}); el tipo está en {@link WebhookEventData#getCreditType()}. */
    public static final String CREDIT_BALANCE_DEPLETED = "credit_balance.depleted";

    /**
     * La orden de pago por uso quedó abierta ({@code open}): nació con cargo o una reversa de su pago la reabrió. El
     * recurso es la orden ({@code usage_order}). De selección explícita.
     */
    public static final String USAGE_ORDER_OPEN = "usage_order.open";

    /**
     * La orden de pago por uso se pagó ({@code paid}); {@link WebhookEventData#getReason()} dice la vía:
     * {@code automaticCharge} o {@code checkout}. De selección explícita.
     */
    public static final String USAGE_ORDER_PAID = "usage_order.paid";

    /** FiscalAPI condonó la orden de pago por uso ({@code waived}). De selección explícita. */
    public static final String USAGE_ORDER_WAIVED = "usage_order.waived";

    /** Una disputa perdida dejó la orden de pago por uso sin pagar ({@code uncollectible}). De selección explícita. */
    public static final String USAGE_ORDER_UNCOLLECTIBLE = "usage_order.uncollectible";

    /**
     * El tenant pasó al esquema de pago por uso ({@code PayAsYouGo}); {@link WebhookEventData#getReason()} es
     * {@code accepted} o {@code restored}. El recurso es el owner del tenant ({@code person}). De selección explícita.
     */
    public static final String BILLING_SCHEME_PAY_AS_YOU_GO = "billing_scheme.pay_as_you_go";

    /**
     * El tenant pasó a prepago ({@code Prepaid}); {@link WebhookEventData#getReason()} es {@code overdue},
     * {@code uncollectible} o {@code ended}. El recurso es el owner del tenant ({@code person}). De selección explícita.
     */
    public static final String BILLING_SCHEME_PREPAID = "billing_scheme.prepaid";

    private WebhookEventTypes() {
    }
}
