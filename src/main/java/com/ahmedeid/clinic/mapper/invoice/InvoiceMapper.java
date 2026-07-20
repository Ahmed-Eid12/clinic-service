package com.ahmedeid.clinic.mapper.invoice;

import com.ahmedeid.clinic.dto.invoice.request.InvoiceRequest;
import com.ahmedeid.clinic.dto.invoice.response.InvoiceResponse;
import com.ahmedeid.clinic.dto.lookup.InvoiceLookupResponse;
import com.ahmedeid.clinic.entities.invoice.Invoice;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {

    @Mapping(target = "patientName",
            expression = "java(invoice.getPatient() == null ? null : invoice.getPatient().getFirstName() + \" \" + invoice.getPatient().getLastName())")
    InvoiceResponse toResponse(Invoice invoice);

    Invoice toEntity(InvoiceRequest request);

    void update(@MappingTarget Invoice invoice,
                InvoiceRequest request);

    default InvoiceLookupResponse getLookup(Invoice invoice) {
        return InvoiceLookupResponse
                .builder()
                .id(invoice.getId())
                .amount(invoice.getTotal())
                .invoiceNumber(invoice.getInvoiceNumber())
                .referenceNumber(invoice.getPatient().getPhone())
                .build();
    }

}