package com.ahmedeid.clinic.service.payment;

import com.ahmedeid.clinic.dto.payment.request.PaymentRequest;
import com.ahmedeid.clinic.dto.payment.response.PaymentResponse;
import com.ahmedeid.clinic.entities.invoice.Invoice;
import com.ahmedeid.clinic.entities.payment.Payment;
import com.ahmedeid.clinic.exception.AppManagementException;
import com.ahmedeid.clinic.mapper.payment.PaymentMapper;
import com.ahmedeid.clinic.report.PaymentInvoiceReport;
import com.ahmedeid.clinic.respository.invoice.InvoiceRepository;
import com.ahmedeid.clinic.respository.payment.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

import static com.ahmedeid.clinic.constant.enums.PaymentStatus.*;
import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.INVOICE_NOT_FOUND;
import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.INVOICE_PAID;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentMapper paymentMapper;
    private final PaymentInvoiceReport paymentInvoiceReport;

    @Override
    public void create(PaymentRequest request) {
        log.info("create payment | pay");

        Invoice invoice = invoiceRepository.findById(request.getInvoiceId())
                .orElseThrow(() ->
                        new AppManagementException("Invoice not found"));

        if (invoice.getPaymentStatus() == PAID) {
            throw new AppManagementException("Invoice is already fully paid.");
        }

        Payment payment = new Payment();
        payment.setInvoiceId(invoice.getId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setReferenceNumber(request.getReferenceNumber());
        payment.setNotes(request.getNotes());
        payment.setPaymentDate(LocalDateTime.now());

        paymentRepository.save(payment);

        BigDecimal alreadyPaid =
                paymentRepository.totalPaid(invoice.getId());
        BigDecimal totalPaid =
                alreadyPaid.add(request.getAmount());

        if (totalPaid.compareTo(BigDecimal.ZERO) == 0) {
            invoice.setPaymentStatus(PENDING);
        } else {
            invoice.setPaymentStatus(PAID);
        }

        invoice.setUpdatedAt(LocalDateTime.now(ZoneId.systemDefault()));

        invoiceRepository.save(invoice);

    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentResponse> history(Long invoiceId) {
        log.info("payment history ");

        return paymentRepository
                .findByInvoiceIdOrderByPaymentDateDesc(invoiceId)
                .stream()
                .map(paymentMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional
    public String createAndReport(PaymentRequest request) {
        log.info("create payment and return invoice to print");

        Invoice invoice = invoiceRepository.findById(request.getInvoiceId())
                .orElseThrow(() ->
                        new AppManagementException(INVOICE_NOT_FOUND));

        if (invoice.getPaymentStatus() == PAID) {
            throw new AppManagementException(INVOICE_PAID);
        }

        Payment payment = new Payment();
        payment.setInvoiceId(invoice.getId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setReferenceNumber(request.getReferenceNumber());
        payment.setNotes(request.getNotes());
        payment.setPaymentDate(LocalDateTime.now());

        paymentRepository.save(payment);

        BigDecimal alreadyPaid =
                paymentRepository.totalPaid(invoice.getId());
        BigDecimal totalPaid =
                alreadyPaid.add(request.getAmount());

        if (totalPaid.compareTo(BigDecimal.ZERO) == 0) {
            invoice.setPaymentStatus(PENDING);
        } else {
            invoice.setPaymentStatus(PAID);
        }
        invoice.setUpdatedAt(LocalDateTime.now(ZoneId.systemDefault()));

        invoiceRepository.save(invoice);

        // return report
        return paymentInvoiceReport.generateBarcodeFile(invoice, request.getPaymentMethod().name());
    }

}