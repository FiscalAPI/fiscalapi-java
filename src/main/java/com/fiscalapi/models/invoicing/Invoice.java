package com.fiscalapi.models.invoicing;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fiscalapi.OptUtil;
import com.fiscalapi.common.BaseDto;
import com.fiscalapi.common.CatalogDto;
import com.fiscalapi.models.invoicing.localTaxes.LocalTax;
import com.fiscalapi.models.invoicing.paymentComplement.InvoicePayment;
import com.fiscalapi.serialization.BigDecimalSerializer;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import static com.fiscalapi.models.invoicing.InvoiceConstants.SAT_DATE_FORMAT_OUT;


/**
 * Modelo anémico que representa una factura electrónica.
 * Contiene toda la información de una factura, como datos del emisor, receptor,
 * productos/servicios, importes, método de pago, tipo de factura, entre otros.
 */
public class Invoice extends BaseDto{

    private String versionCode;
    private String series;
    private String number;
    private String uuid;
    private Integer consecutive;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal subtotal;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal discount;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal total;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal totalTransferredTaxes;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal totalWithheldTaxes;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal totalFederalTransferredTaxes;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal totalFederalWithheldTaxes;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal totalLocalTransferredTaxes;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal totalLocalWithheldTaxes;
    private List<LocalTax> localTaxes;
    @JsonIgnore
    private LocalDateTime date;
    private String paymentFormCode;
    private String paymentConditions;
    private String currencyCode;
    private String typeCode;
    private String expeditionZipCode;
    private String exportCode;
    private String paymentMethodCode;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal exchangeRate;
    private InvoiceIssuer issuer;
    private InvoiceRecipient recipient;
    private List<InvoiceItem> items;
    private GlobalInformation globalInformation;
    private List<RelatedInvoice> relatedInvoices;
    private List<InvoicePayment> payments;
    private Complement complement;
    private List<InvoiceResponse> responses;


    private CatalogDto status;
    private String tenantId;

    /**
     * Constructor por defecto
     */
    public Invoice() {
        this.versionCode = "4.0";
        this.currencyCode = "MXN";
        this.exportCode = "01";
        //this.exchangeRate = 1.0;
    }

    /**
     * @return Número de la factura (atributo Folio del CFDI)
     */
    public String getNumber() {
        return number;
    }

    /**
     * @param number Número de la factura (1-40 caracteres alfanuméricos)
     */
    public void setNumber(String number) {
        this.number = number;
    }

    /**
     * @return Identificador único universal de la factura timbrada
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * @param uuid Identificador único universal (UUID) asignado por el PAC al timbrar la factura
     */
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * @return Número consecutivo interno de control
     */
    public Integer getConsecutive() {
        return consecutive;
    }

    /**
     * @param consecutive Número consecutivo interno para control del sistema
     */
    public void setConsecutive(Integer consecutive) {
        this.consecutive = consecutive;
    }

    /**
     * @return Subtotal de la factura antes de impuestos y descuentos
     */
    public BigDecimal getSubtotal() {
        return subtotal;
    }

    /**
     * @param subtotal Suma de los importes de los conceptos antes de descuentos e impuestos
     */
    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    /**
     * @return Monto total de descuentos aplicados a la factura
     */
    public BigDecimal getDiscount() {
        return discount;
    }

    /**
     * @param discount Monto total de los descuentos aplicables
     */
    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    /**
     * @return Monto total de la factura incluyendo impuestos
     */
    public BigDecimal getTotal() {
        return total;
    }

    /**
     * @param total Monto total de la factura incluyendo impuestos
     */
    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    /**
     * @return Total de impuestos trasladados, en la moneda de la factura, con los impuestos locales; 0 en pagos y
     * nómina. Llega al crear y en {@code getById}. Solo lectura.
     */
    public BigDecimal getTotalTransferredTaxes() {
        return totalTransferredTaxes;
    }

    /**
     * @param totalTransferredTaxes Total de impuestos trasladados. Lo asigna el API; al crear no se envía.
     */
    public void setTotalTransferredTaxes(BigDecimal totalTransferredTaxes) {
        this.totalTransferredTaxes = totalTransferredTaxes;
    }

    /**
     * @return Total de impuestos retenidos, en la moneda de la factura, con los impuestos locales; 0 en pagos y
     * nómina. Llega al crear y en {@code getById}. Solo lectura.
     */
    public BigDecimal getTotalWithheldTaxes() {
        return totalWithheldTaxes;
    }

    /**
     * @param totalWithheldTaxes Total de impuestos retenidos. Lo asigna el API; al crear no se envía.
     */
    public void setTotalWithheldTaxes(BigDecimal totalWithheldTaxes) {
        this.totalWithheldTaxes = totalWithheldTaxes;
    }

    /**
     * @return Total de impuestos federales trasladados. Solo llega en {@code getById(id, true)}; sin detalles y al
     * crear es null. Solo lectura.
     */
    public BigDecimal getTotalFederalTransferredTaxes() {
        return totalFederalTransferredTaxes;
    }

    /**
     * @param totalFederalTransferredTaxes Total de impuestos federales trasladados. Lo asigna el API; al crear no se
     * envía.
     */
    public void setTotalFederalTransferredTaxes(BigDecimal totalFederalTransferredTaxes) {
        this.totalFederalTransferredTaxes = totalFederalTransferredTaxes;
    }

    /**
     * @return Total de impuestos federales retenidos. Solo llega en {@code getById(id, true)}; sin detalles y al crear
     * es null. Solo lectura.
     */
    public BigDecimal getTotalFederalWithheldTaxes() {
        return totalFederalWithheldTaxes;
    }

    /**
     * @param totalFederalWithheldTaxes Total de impuestos federales retenidos. Lo asigna el API; al crear no se envía.
     */
    public void setTotalFederalWithheldTaxes(BigDecimal totalFederalWithheldTaxes) {
        this.totalFederalWithheldTaxes = totalFederalWithheldTaxes;
    }

    /**
     * @return Total de impuestos locales trasladados. Solo llega en {@code getById(id, true)}; sin detalles y al crear
     * es null. Solo lectura.
     */
    public BigDecimal getTotalLocalTransferredTaxes() {
        return totalLocalTransferredTaxes;
    }

    /**
     * @param totalLocalTransferredTaxes Total de impuestos locales trasladados. Lo asigna el API; al crear no se envía.
     */
    public void setTotalLocalTransferredTaxes(BigDecimal totalLocalTransferredTaxes) {
        this.totalLocalTransferredTaxes = totalLocalTransferredTaxes;
    }

    /**
     * @return Total de impuestos locales retenidos. Solo llega en {@code getById(id, true)}; sin detalles y al crear es
     * null. Solo lectura.
     */
    public BigDecimal getTotalLocalWithheldTaxes() {
        return totalLocalWithheldTaxes;
    }

    /**
     * @param totalLocalWithheldTaxes Total de impuestos locales retenidos. Lo asigna el API; al crear no se envía.
     */
    public void setTotalLocalWithheldTaxes(BigDecimal totalLocalWithheldTaxes) {
        this.totalLocalWithheldTaxes = totalLocalWithheldTaxes;
    }

    /**
     * @return Impuestos locales timbrados ({@code taxName}, {@code taxRate} en porcentaje, {@code taxAmount} y
     * {@code taxFlagCode} T o R). Solo llega en {@code getById(id, true)}: vacía sin complemento de impuestos locales;
     * sin detalles y al crear es null. Solo lectura.
     */
    public List<LocalTax> getLocalTaxes() {
        return localTaxes;
    }

    /**
     * @param localTaxes Impuestos locales timbrados. Los asigna el API; al crear no se envían (los impuestos locales de
     * la factura van en el complemento).
     */
    public void setLocalTaxes(List<LocalTax> localTaxes) {
        this.localTaxes = localTaxes;
    }



    /**
     * @return Código de la versión de la factura
     */
    public String getVersionCode() {
        return versionCode;
    }

    /**
     * @param versionCode Código de la versión de la factura
     */
    public void setVersionCode(String versionCode) {
        this.versionCode = versionCode;
    }

    /**
     * @return Número de serie para control interno
     */
    public String getSeries() {
        return series;
    }

    /**
     * @param series Número de serie para control interno (1-25 caracteres alfanuméricos)
     */
    public void setSeries(String series) {
        this.series = series;
    }

    /**
     * @return Fecha y hora de expedición del comprobante fiscal
     */
    @JsonIgnore
    public LocalDateTime getDate() {
        return date;
    }

    /**
     * @param date Fecha y hora de expedición como objeto LocalDateTime
     */
    @JsonIgnore
    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    /**
     * Obtiene la fecha en formato SAT para serialización JSON.
     * Este método se serializa como "date" en el JSON resultante.
     * Siempre se formatea exactamente como 'yyyy-MM-ddTHH:mm:ss' (sin fracciones ni zona)
     *
     * @return Fecha y hora de expedición formateada según el estándar del SAT
     */
    @JsonProperty("date")
    public String getSatDate() {
        if (date == null) {
            return null;
        }
        return date.format(SAT_DATE_FORMAT_OUT);
    }

    /**
     * Establece la fecha a partir de una cadena en formato SAT.
     * Este método deserializa el campo "date" del JSON recibido.
     * Acepta varios formatos de entrada (con milisegundos, con zona horaria, etc.)
     *
     * @param satDate Fecha y hora en formato de texto del SAT
     */
    @JsonProperty("date")
    public void setSatDate(String satDate) {
        this.date = OptUtil.parseLocalDateTime(satDate);
    }

    /**
     * @return Código de la forma de pago para la factura
     */
    public String getPaymentFormCode() {
        return paymentFormCode;
    }

    /**
     * @param paymentFormCode Código de la forma de pago (Catálogo del SAT c_FormaPago)
     */
    public void setPaymentFormCode(String paymentFormCode) {
        this.paymentFormCode = paymentFormCode;
    }

    /**
     * @return Código de la moneda utilizada para expresar los montos
     */
    public String getCurrencyCode() {
        return currencyCode;
    }

    /**
     * @param currencyCode Código de la moneda (Catálogo del SAT c_Moneda)
     */
    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    /**
     * @return Código de tipo de factura
     */
    public String getTypeCode() {
        return typeCode;
    }

    /**
     * @param typeCode Código de tipo de factura (Catálogo del SAT c_TipoDeComprobante)
     */
    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    /**
     * @return Código postal del emisor
     */
    public String getExpeditionZipCode() {
        return expeditionZipCode;
    }

    /**
     * @param expeditionZipCode Código postal del emisor según constancia de situación fiscal
     */
    public void setExpeditionZipCode(String expeditionZipCode) {
        this.expeditionZipCode = expeditionZipCode;
    }

    /**
     * @return Código que identifica si la factura ampara una operación de exportación
     */
    public String getExportCode() {
        return exportCode;
    }

    /**
     * @param exportCode Código de exportación (Catálogo del SAT c_Exportacion)
     */
    public void setExportCode(String exportCode) {
        this.exportCode = exportCode;
    }

    /**
     * @return Código de método para la factura de pago
     */
    public String getPaymentMethodCode() {
        return paymentMethodCode;
    }

    /**
     * @param paymentMethodCode Código del método de pago (Catálogo del SAT c_MetodoPago)
     */
    public void setPaymentMethodCode(String paymentMethodCode) {
        this.paymentMethodCode = paymentMethodCode;
    }

    /**
     * @return Tipo de cambio conforme a la moneda registrada
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }

    /**
     * @param exchangeRate Tipo de cambio. Obligatorio con una moneda distinta de MXN y XXX: el del día de la operación. Con MXN y XXX puede omitirse
     */
    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    /**
     * @return Datos del emisor de la factura
     */
    public InvoiceIssuer getIssuer() {
        return issuer;
    }

    /**
     * @param issuer Datos del emisor de la factura
     */
    public void setIssuer(InvoiceIssuer issuer) {
        this.issuer = issuer;
    }

    /**
     * @return Datos del receptor de la factura
     */
    public InvoiceRecipient getRecipient() {
        return recipient;
    }

    /**
     * @param recipient Datos del receptor de la factura
     */
    public void setRecipient(InvoiceRecipient recipient) {
        this.recipient = recipient;
    }

    /**
     * @return Lista de ítems o conceptos de la factura
     */
    public List<InvoiceItem> getItems() {
        return items;
    }

    /**
     * @param items Lista de ítems o conceptos de la factura
     */
    public void setItems(List<InvoiceItem> items) {
        this.items = items;
    }

    /**
     * @return Información global de la factura
     */
    public GlobalInformation getGlobalInformation() {
        return globalInformation;
    }

    /**
     * @param globalInformation Información global de la factura
     */
    public void setGlobalInformation(GlobalInformation globalInformation) {
        this.globalInformation = globalInformation;
    }

    /**
     * @return Lista de facturas relacionadas
     */
    public List<RelatedInvoice> getRelatedInvoices() {
        return relatedInvoices;
    }

    /**
     * @param relatedInvoices Lista de facturas relacionadas
     */
    public void setRelatedInvoices(List<RelatedInvoice> relatedInvoices) {
        this.relatedInvoices = relatedInvoices;
    }

    /**
     * @return estado asociado a la factura
     */
    public CatalogDto getStatus() {
        return status;
    }

    /**
     * @return Lista de pagos asociados a la factura
     */
    public List<InvoicePayment> getPayments() {
        return payments;
    }

    /**
     * @param payments Lista de pagos asociados a la factura
     */
    public void setPayments(List<InvoicePayment> payments) {
        this.payments = payments;
    }

    /**
     * @return Lista de respuestas asociadas a la factura
     */
    public List<InvoiceResponse> getResponses() {
        return responses;
    }

    /**
     * @param responses Lista de respuestas asociadas a la factura
     */
    public void setResponses(List<InvoiceResponse> responses) {
        this.responses = responses;
    }

    /**
     *
     * @return Complemento de la factura
     */
    public Complement getComplement() {
        return complement;
    }

    /**
     *
     * @param complement Complemento asociado a la factura
     */
    public void setComplement(Complement complement) {
        this.complement = complement;
    }

    public String getPaymentConditions() {
        return paymentConditions;
    }

    public void setPaymentConditions(String paymentConditions) {
        this.paymentConditions = paymentConditions;
    }

    /**
     * @return ID del tenant al que pertenece la factura. Solo lectura.
     */
    public String getTenantId() {
        return tenantId;
    }

    /**
     * @param tenantId ID del tenant al que pertenece la factura. Lo asigna el API.
     */
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }
}