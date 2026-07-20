package com.ahmedeid.clinic.respository.invoice;

import com.ahmedeid.clinic.entities.invoice.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long>, JpaSpecificationExecutor<Invoice> {

    Optional<Invoice> findByIdAndDeletedFalse(Long id);

    @Query("""
            select coalesce(sum(i.total),0)
            from Invoice i
            where i.deleted = false
            and i.paymentStatus = 'PAID'
            """)
    BigDecimal totalRevenue();

    @Query("""
            select count(i)
            from Invoice i
            where i.deleted = false
            and i.paymentStatus <> 'PAID'
            """)
    Long unpaidInvoices();

    @Query("""
            FROM Invoice i
            left join fetch i.patient p
            left join fetch i.appointment a
            left join fetch i.items item
            
            WHERE p.id= :patientId
            AND i.paymentStatus <> 'PAID'
            AND i.deleted = false
            """)
    List<Invoice> findByPatientAndNotPaid(Long patientId);
}