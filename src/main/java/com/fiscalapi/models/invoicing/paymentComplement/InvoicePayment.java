package com.fiscalapi.models.invoicing.paymentComplement;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fiscalapi.OptUtil;
import com.fiscalapi.serialization.BigDecimalSerializer;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static com.fiscalapi.models.invoicing.InvoiceConstants.SAT_DATE_FORMAT_OUT;


// Pago o pagos para liquidar una factura previa
public class InvoicePayment {
    @JsonIgnore
    private LocalDateTime paymentDate;
    private String paymentFormCode;
    private String currencyCode;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal exchangeRate;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal amount;
    private String sourceBankTin;
    private String sourceBankAccount;
    private String targetBankTin;
    private String targetBankAccount;
    // Obligatorio cuando sourceBankTin es XEXX010101000 (NomBancoOrdExt).
    private String foreignBankName;
    // Datos del comprobante SPEI (TipoCadPago, CertPago, CadPago y SelloPago): los cuatro o ninguno.
    private String paymentTypeCode;
    private String base64PaymentCertificate;
    private String paymentOriginalString;
    private String signatureValue;
    private List<PaidInvoice> paidInvoices;


    /**
     * @return Fecha y hora de expedición del comprobante fiscal
     */
    @JsonIgnore
    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    /**
     * @param date Fecha y hora de expedición como objeto LocalDateTime
     */
    @JsonIgnore
    public void setPaymentDate(LocalDateTime date) {
        this.paymentDate = date;
    }

    /**
     * Obtiene la fecha en formato SAT para serialización JSON.
     * Este método se serializa como "date" en el JSON resultante.
     * Siempre se formatea exactamente como 'yyyy-MM-ddTHH:mm:ss' (sin fracciones ni zona)
     *
     * @return Fecha y hora de expedición formateada según el estándar del SAT
     */
    @JsonProperty("paymentDate")
    public String getSatDate() {
        if (paymentDate == null) {
            return null;
        }
        return paymentDate.format(SAT_DATE_FORMAT_OUT);
    }

    /**
     * Establece la fecha a partir de una cadena en formato SAT.
     * Este método deserializa el campo "date" del JSON recibido.
     * Acepta varios formatos de entrada (con milisegundos, con zona horaria, etc.)
     *
     * @param satDate Fecha y hora en formato de texto del SAT
     */
    @JsonProperty("paymentDate")
    public void setSatDate(String satDate) {
        this.paymentDate = OptUtil.parseLocalDateTime(satDate);
    }

    public String getPaymentFormCode() {
        return paymentFormCode;
    }
    public void setPaymentFormCode(String paymentFormCode) {
        this.paymentFormCode = paymentFormCode;
    }
    public String getCurrencyCode() {
        return currencyCode;
    }
    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }
    /**
     * @return Tipo de cambio de la moneda del pago a MXN; null si no se asignó
     */
    public BigDecimal getExchangeRate() {
        return exchangeRate;
    }
    /**
     * @param exchangeRate Tipo de cambio de la moneda del pago a MXN. Obligatorio con una moneda distinta de MXN; con MXN puede omitirse
     */
    public void setExchangeRate(BigDecimal exchangeRate) {
        this.exchangeRate = exchangeRate;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public String getSourceBankTin() {
        return sourceBankTin;
    }
    public void setSourceBankTin(String sourceBankTin) {
        this.sourceBankTin = sourceBankTin;
    }
    public String getSourceBankAccount() {
        return sourceBankAccount;
    }
    public void setSourceBankAccount(String sourceBankAccount) {
        this.sourceBankAccount = sourceBankAccount;
    }
    public String getTargetBankTin() {
        return targetBankTin;
    }
    public void setTargetBankTin(String targetBankTin) {
        this.targetBankTin = targetBankTin;
    }
    public String getTargetBankAccount() {
        return targetBankAccount;
    }
    public void setTargetBankAccount(String targetBankAccount) {
        this.targetBankAccount = targetBankAccount;
    }
    public String getForeignBankName() {
        return foreignBankName;
    }
    public void setForeignBankName(String foreignBankName) {
        this.foreignBankName = foreignBankName;
    }
    /**
     * @return Tipo de cadena de pago (TipoCadPago): "01", SPEI
     */
    public String getPaymentTypeCode() {
        return paymentTypeCode;
    }
    public void setPaymentTypeCode(String paymentTypeCode) {
        this.paymentTypeCode = paymentTypeCode;
    }
    /**
     * @return Certificado del comprobante de pago, en base64 (CertPago)
     */
    public String getBase64PaymentCertificate() {
        return base64PaymentCertificate;
    }
    public void setBase64PaymentCertificate(String base64PaymentCertificate) {
        this.base64PaymentCertificate = base64PaymentCertificate;
    }
    /**
     * @return Cadena original del comprobante de pago (CadPago)
     */
    public String getPaymentOriginalString() {
        return paymentOriginalString;
    }
    public void setPaymentOriginalString(String paymentOriginalString) {
        this.paymentOriginalString = paymentOriginalString;
    }
    /**
     * @return Sello digital del comprobante de pago, en base64 (SelloPago)
     */
    public String getSignatureValue() {
        return signatureValue;
    }
    public void setSignatureValue(String signatureValue) {
        this.signatureValue = signatureValue;
    }
    public List<PaidInvoice> getPaidInvoices() {
        return paidInvoices;
    }
    public void setPaidInvoices(List<PaidInvoice> paidInvoices) {
        this.paidInvoices = paidInvoices;
    }
}