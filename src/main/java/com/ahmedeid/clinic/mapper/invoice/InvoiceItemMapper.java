package com.ahmedeid.clinic.mapper.invoice;

import com.ahmedeid.clinic.dto.invoice.request.InvoiceItemRequest;
import com.ahmedeid.clinic.dto.invoice.response.InvoiceItemResponse;
import com.ahmedeid.clinic.entities.invoice.InvoiceItem;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InvoiceItemMapper {

    InvoiceItem toEntity(InvoiceItemRequest request);

    InvoiceItemResponse toResponse(InvoiceItem entity);

}