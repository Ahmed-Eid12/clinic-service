package com.ahmedeid.clinic.dto.invoice.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class InvoiceRequest {

    private Long patientId;
    private Long appointmentId;

    @DecimalMin(value = "0.00")
    private BigDecimal vat = BigDecimal.ZERO;

    @DecimalMin(value = "0.00")
    private BigDecimal discount = BigDecimal.ZERO;

    @NotEmpty
    private List<InvoiceItemRequest> items;

}