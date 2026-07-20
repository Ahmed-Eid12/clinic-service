package com.ahmedeid.clinic.dto.invoice.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class InvoiceSearchRequest {

    private String invoiceNumber;
    private Long patientId;
    private String paymentStatus;
    private LocalDate fromDate;
    private LocalDate toDate;

}