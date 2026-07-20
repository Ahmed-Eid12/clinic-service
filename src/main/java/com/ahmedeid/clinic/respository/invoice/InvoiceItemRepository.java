package com.ahmedeid.clinic.respository.invoice;

import com.ahmedeid.clinic.entities.invoice.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {

    @Modifying
    @Query("DELETE InvoiceItem ii WHERE ii.invoiceId = :invoiceId")
    void deleteByInvoiceId(Long invoiceId);

}