package com.ahmedeid.clinic.service.invoice;

import com.ahmedeid.clinic.dto.invoice.request.InvoiceRequest;
import com.ahmedeid.clinic.dto.invoice.request.InvoiceSearchRequest;
import com.ahmedeid.clinic.dto.invoice.response.InvoiceResponse;
import com.ahmedeid.clinic.dto.page.response.PageResponse;

public interface InvoiceService {

    InvoiceResponse create(InvoiceRequest request);

    InvoiceResponse update(Long id,
                           InvoiceRequest request);

    InvoiceResponse findById(Long id);

    void delete(Long id);

    PageResponse<InvoiceResponse> search(
            InvoiceSearchRequest request,
            int page,
            int size,
            String sortBy,
            String direction);

}