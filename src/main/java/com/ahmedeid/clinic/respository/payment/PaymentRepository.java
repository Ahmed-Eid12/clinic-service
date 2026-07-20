package com.ahmedeid.clinic.respository.payment;

import com.ahmedeid.clinic.entities.payment.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByInvoiceIdOrderByPaymentDateDesc(Long invoiceId);

    @Query("""
            select coalesce(sum(p.amount),0)
            from Payment p
            where p.invoiceId = :invoiceId
            """)
    BigDecimal totalPaid(@Param("invoiceId") Long invoiceId);
}