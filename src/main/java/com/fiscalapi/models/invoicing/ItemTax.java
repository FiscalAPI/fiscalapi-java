package com.fiscalapi.models.invoicing;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fiscalapi.serialization.BigDecimalSerializer;

import java.math.BigDecimal;

// Impuestos aplicables al concepto
public class ItemTax {
    private String taxCode;
    private String taxTypeCode;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal taxRate;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal base;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal amount;
    private String taxFlagCode;

    public String getTaxCode() {
        return taxCode;
    }
    public void setTaxCode(String taxCode) {
        this.taxCode = taxCode;
    }
    public String getTaxTypeCode() {
        return taxTypeCode;
    }
    public void setTaxTypeCode(String taxTypeCode) {
        this.taxTypeCode = taxTypeCode;
    }
    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }
    /**
     * Base en las unidades de la cuota, hasta 6 decimales. Obligatoria con Cuota; con Tasa o Exento FiscalAPI la calcula.
     * En la respuesta es la base con la que se timbró el traslado o la retención.
     */
    public BigDecimal getBase() {
        return base;
    }
    public void setBase(BigDecimal base) {
        this.base = base;
    }
    /** Importe del traslado o la retención timbrado. Llega al crear y en getById; lo asigna el API y al crear no se envía. */
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public String getTaxFlagCode() {
        return taxFlagCode;
    }
    public void setTaxFlagCode(String taxFlagCode) {
        this.taxFlagCode = taxFlagCode;
    }
}