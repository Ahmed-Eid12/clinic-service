package com.ahmedeid.clinic.specification.invoice;

import com.ahmedeid.clinic.dto.invoice.request.InvoiceSearchRequest;
import com.ahmedeid.clinic.entities.invoice.Invoice;
import org.springframework.data.jpa.domain.Specification;

public interface InvoiceSpecification {

    Specification<Invoice> search(InvoiceSearchRequest request);
}