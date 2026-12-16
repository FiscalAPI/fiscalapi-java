package com.fiscalapi.models.reporting;

import com.fiscalapi.common.BaseDto;

/**
 * Reporte que una regla de reporte puede usar en sus campos *ReportId.
 */
public class Report extends BaseDto {

    private String description;
    private String category;

    /**
     * Constructor por defecto
     */
    public Report() {
    }

    /**
     * @return Descripción del reporte
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description Descripción del reporte
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * @return Categoría del reporte: System (del sistema, en todos los tenants) o Custom (personalizado del tenant)
     */
    public String getCategory() {
        return category;
    }

    /**
     * @param category Categoría del reporte: System o Custom
     */
    public void setCategory(String category) {
        this.category = category;
    }
}
