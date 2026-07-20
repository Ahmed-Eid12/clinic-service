package com.ahmedeid.clinic.dto.invoice.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class InvoiceResponse {

    private Long id;
    private String invoiceNumber;
    private Long patientId;
    private String patientName;
    private Long appointmentId;
    private LocalDate invoiceDate;
    private BigDecimal subTotal;
    private BigDecimal vat;
    private BigDecimal discount;
    private BigDecimal total;
    private String paymentStatus;
    private List<InvoiceItemResponse> items;

}