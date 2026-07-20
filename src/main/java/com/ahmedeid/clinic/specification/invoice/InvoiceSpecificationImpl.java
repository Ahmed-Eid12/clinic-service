package com.ahmedeid.clinic.specification.invoice;

import com.ahmedeid.clinic.dto.invoice.request.InvoiceSearchRequest;
import com.ahmedeid.clinic.entities.invoice.Invoice;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class InvoiceSpecificationImpl implements InvoiceSpecification {

    @Override
    public Specification<Invoice> search(InvoiceSearchRequest request) {
        return (root, query, cb) -> {

            var predicate = cb.conjunction();

            predicate = cb.and(
                    predicate,
                    cb.isFalse(root.get("deleted"))
            );

            if (request.getInvoiceNumber() != null &&
                    !request.getInvoiceNumber().isBlank()) {

                predicate = cb.and(
                        predicate,
                        cb.like(
                                cb.lower(root.get("invoiceNumber")),
                                "%" + request.getInvoiceNumber().toLowerCase() + "%"
                        )
                );

            }

            if (request.getPatientId() != null && request.getPatientId() != 0) {
                predicate = cb.and(
                        predicate,
                        cb.equal(root.get("patientId"),
                                request.getPatientId())
                );

            }

            if (request.getPaymentStatus() != null && !request.getPaymentStatus().isBlank()) {
                predicate = cb.and(
                        predicate,
                        cb.equal(root.get("paymentStatus"),
                                request.getPaymentStatus())
                );

            }

            if (request.getFromDate() != null) {
                predicate = cb.and(
                        predicate,
                        cb.greaterThanOrEqualTo(
                                root.get("invoiceDate"),
                                request.getFromDate()
                        )
                );

            }

            if (request.getToDate() != null) {
                predicate = cb.and(
                        predicate,
                        cb.lessThanOrEqualTo(
                                root.get("invoiceDate"),
                                request.getToDate()
                        )
                );

            }

            return predicate;
        };
    }
}