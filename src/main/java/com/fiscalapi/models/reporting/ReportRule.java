package com.fiscalapi.models.reporting;

import com.fiscalapi.common.BaseDto;

/**
 * Regla de reporte: el logo, los colores y los reportes con que FiscalAPI genera el PDF de los CFDI de un RFC
 * emisor o, sin RFC, de toda la cuenta. La misma clase sirve para leer, crear y actualizar una regla.
 */
public class ReportRule extends BaseDto {

    private String tin;
    private String base64Logo;
    private String bandColor;
    private String fontColor;
    private String incomeReportId;
    private String creditNoteReportId;
    private String paymentReportId;
    private String payrollReportId;
    private String transportationReportId;
    private String tenantId;

    /**
     * Constructor por defecto
     */
    public ReportRule() {
    }

    /**
     * @return RFC del emisor cuyos PDF usan la regla; null si la regla es la general de la cuenta
     */
    public String getTin() {
        return tin;
    }

    /**
     * @param tin RFC del emisor cuyos PDF usan la regla; null para la regla general de la cuenta
     */
    public void setTin(String tin) {
        this.tin = tin;
    }

    /**
     * @return Logo del PDF en base64
     */
    public String getBase64Logo() {
        return base64Logo;
    }

    /**
     * @param base64Logo Logo del PDF: imagen PNG o JPEG en base64, sin el prefijo data:, de máximo 1 MB
     */
    public void setBase64Logo(String base64Logo) {
        this.base64Logo = base64Logo;
    }

    /**
     * @return Color de las bandas del PDF (#RRGGBB)
     */
    public String getBandColor() {
        return bandColor;
    }

    /**
     * @param bandColor Color de las bandas del PDF, en formato #RRGGBB
     */
    public void setBandColor(String bandColor) {
        this.bandColor = bandColor;
    }

    /**
     * @return Color del texto sobre las bandas del PDF (#RRGGBB)
     */
    public String getFontColor() {
        return fontColor;
    }

    /**
     * @param fontColor Color del texto sobre las bandas del PDF, en formato #RRGGBB
     */
    public void setFontColor(String fontColor) {
        this.fontColor = fontColor;
    }

    /**
     * @return Id del reporte de los CFDI de ingreso (I)
     */
    public String getIncomeReportId() {
        return incomeReportId;
    }

    /**
     * @param incomeReportId Id del reporte de los CFDI de ingreso (I), de los que lista {@code getList()} del servicio de reportes.
     *                       Opcional al crear: sin él se usa el reporte del sistema de su tipo.
     */
    public void setIncomeReportId(String incomeReportId) {
        this.incomeReportId = incomeReportId;
    }

    /**
     * @return Id del reporte de los CFDI de egreso (E)
     */
    public String getCreditNoteReportId() {
        return creditNoteReportId;
    }

    /**
     * @param creditNoteReportId Id del reporte de los CFDI de egreso (E). Opcional al crear: sin él se usa el reporte del sistema de su tipo.
     */
    public void setCreditNoteReportId(String creditNoteReportId) {
        this.creditNoteReportId = creditNoteReportId;
    }

    /**
     * @return Id del reporte de los CFDI de pago (P)
     */
    public String getPaymentReportId() {
        return paymentReportId;
    }

    /**
     * @param paymentReportId Id del reporte de los CFDI de pago (P). Opcional al crear: sin él se usa el reporte del sistema de su tipo.
     */
    public void setPaymentReportId(String paymentReportId) {
        this.paymentReportId = paymentReportId;
    }

    /**
     * @return Id del reporte de los CFDI de nómina (N)
     */
    public String getPayrollReportId() {
        return payrollReportId;
    }

    /**
     * @param payrollReportId Id del reporte de los CFDI de nómina (N). Opcional al crear: sin él se usa el reporte del sistema de su tipo.
     */
    public void setPayrollReportId(String payrollReportId) {
        this.payrollReportId = payrollReportId;
    }

    /**
     * @return Id del reporte de los CFDI de traslado (T)
     */
    public String getTransportationReportId() {
        return transportationReportId;
    }

    /**
     * @param transportationReportId Id del reporte de los CFDI de traslado (T). Opcional al crear: sin él se usa el reporte del sistema de su tipo.
     */
    public void setTransportationReportId(String transportationReportId) {
        this.transportationReportId = transportationReportId;
    }

    /**
     * @return ID del tenant al que pertenece la regla. Solo lectura.
     */
    public String getTenantId() {
        return tenantId;
    }

    /**
     * @param tenantId ID del tenant al que pertenece la regla. Lo asigna el API.
     */
    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }
}
