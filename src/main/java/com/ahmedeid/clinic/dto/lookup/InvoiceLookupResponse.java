package com.ahmedeid.clinic.dto.lookup;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceLookupResponse {

    private Long id;
    private String invoiceNumber;
    private BigDecimal amount;
    private String referenceNumber;
}