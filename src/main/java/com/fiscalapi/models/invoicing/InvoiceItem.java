package com.fiscalapi.models.invoicing;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fiscalapi.serialization.BigDecimalSerializer;

import java.math.BigDecimal;
import java.util.List;

// Concepto de la factura (producto o servicio)
public class InvoiceItem {
    private String id;
    private String itemCode;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal quantity;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal discount;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal amount;
    private String unitOfMeasurementCode;
    private String unitOfMeasurement;
    private String description;
    @JsonSerialize(using = BigDecimalSerializer.class)
    private BigDecimal unitPrice;
    private String taxObjectCode;
    private String itemSku;
    private List<ItemTax> itemTaxes;
    private OnBehalfOf onBehalfOf;
    /**
     * Id del ticket de Auto CFDI que este concepto factura (opcional). Solo en una factura global de ingreso (tipo I con
     * globalInformation) con el emisor por referencia (issuer.id). Un ticket puede ir en varios conceptos, uno por grupo
     * de objeto de impuesto e impuestos; la suma de sus conceptos debe reflejar el ticket. En null no se envia, aunque el
     * ObjectMapper incluya los null: sin ticketId la peticion es la de siempre.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String ticketId;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getItemCode() {
        return itemCode;
    }
    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }
    public BigDecimal getQuantity() {
        return quantity;
    }
    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }
    public BigDecimal getDiscount() {
        return discount;
    }
    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }
    /** Importe del concepto (Importe del CFDI). Llega al crear y en getById; lo asigna el API y al crear no se envía. */
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public String getUnitOfMeasurementCode() {
        return unitOfMeasurementCode;
    }
    public void setUnitOfMeasurementCode(String unitOfMeasurementCode) {
        this.unitOfMeasurementCode = unitOfMeasurementCode;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
    public String getTaxObjectCode() {
        return taxObjectCode;
    }
    public void setTaxObjectCode(String taxObjectCode) {
        this.taxObjectCode = taxObjectCode;
    }
    public String getItemSku() {
        return itemSku;
    }
    public void setItemSku(String itemSku) {
        this.itemSku = itemSku;
    }
    public List<ItemTax> getItemTaxes() {
        return itemTaxes;
    }
    public void setItemTaxes(List<ItemTax> itemTaxes) {
        this.itemTaxes = itemTaxes;
    }

    public String getUnitOfMeasurement() {
        return unitOfMeasurement;
    }

    public void setUnitOfMeasurement(String unitOfMeasurement) {
        this.unitOfMeasurement = unitOfMeasurement;
    }

    public OnBehalfOf getOnBehalfOf() {
        return onBehalfOf;
    }

    public void setOnBehalfOf(OnBehalfOf onBehalfOf) {
        this.onBehalfOf = onBehalfOf;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }
}