package com.ahmedeid.clinic.service.invoice;

import com.ahmedeid.clinic.constant.enums.PaymentStatus;
import com.ahmedeid.clinic.dto.invoice.request.InvoiceItemRequest;
import com.ahmedeid.clinic.dto.invoice.request.InvoiceRequest;
import com.ahmedeid.clinic.dto.invoice.request.InvoiceSearchRequest;
import com.ahmedeid.clinic.dto.invoice.response.InvoiceResponse;
import com.ahmedeid.clinic.dto.page.response.PageResponse;
import com.ahmedeid.clinic.entities.invoice.Invoice;
import com.ahmedeid.clinic.entities.invoice.InvoiceItem;
import com.ahmedeid.clinic.exception.AppManagementException;
import com.ahmedeid.clinic.mapper.invoice.InvoiceItemMapper;
import com.ahmedeid.clinic.mapper.invoice.InvoiceMapper;
import com.ahmedeid.clinic.respository.invoice.InvoiceItemRepository;
import com.ahmedeid.clinic.respository.invoice.InvoiceRepository;
import com.ahmedeid.clinic.specification.invoice.InvoiceSpecification;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.DESC;
import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.INVOICE_NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class InvoiceServiceImpl implements InvoiceService {

    private final InvoiceRepository invoiceRepository;
    private final InvoiceItemRepository invoiceItemRepository;
    private final InvoiceSpecification invoiceSpecification;
    private final InvoiceMapper invoiceMapper;
    private final InvoiceItemMapper invoiceItemMapper;

    @Override
    @Transactional
    public InvoiceResponse create(InvoiceRequest request) {
        log.info("create invoice");

        // Calculate Sub Total
        BigDecimal subTotal = request.getItems()
                .stream()
                .map(item -> item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate VAT
        BigDecimal vatAmount = subTotal
                .multiply(request.getVat())
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // Calculate Discount
        BigDecimal discountAmount = subTotal
                .multiply(request.getDiscount())
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // Calculate Total
        BigDecimal total = subTotal
                .add(vatAmount)
                .subtract(discountAmount);

        // Create Invoice
        Invoice invoice = new Invoice();

        invoice.setPatientId(request.getPatientId());
        invoice.setAppointmentId(request.getAppointmentId());
        invoice.setInvoiceDate(LocalDate.now(ZoneId.systemDefault()));
        invoice.setInvoiceNumber(generateInvoiceNumber());
        invoice.setPaymentStatus(PaymentStatus.PENDING);
        invoice.setSubTotal(subTotal);
        invoice.setVat(request.getVat());
        invoice.setDiscount(request.getDiscount());
        invoice.setVatAmount(vatAmount);
        invoice.setDiscountAmount(discountAmount);
        invoice.setTotal(total);
        invoice.setCreatedAt(LocalDateTime.now(ZoneId.systemDefault()));

        // Save Invoice First
        invoice = invoiceRepository.save(invoice);

        // Create Invoice Items
        List<InvoiceItem> items = new ArrayList<>();

        for (InvoiceItemRequest itemRequest : request.getItems()) {

            InvoiceItem item = new InvoiceItem();
            item.setInvoiceId(invoice.getId());
            item.setDescription(itemRequest.getDescription());
            item.setQuantity(itemRequest.getQuantity());
            item.setUnitPrice(itemRequest.getUnitPrice());
            item.setTotal(
                    itemRequest.getUnitPrice()
                            .multiply(BigDecimal.valueOf(itemRequest.getQuantity()))
            );
            items.add(item);
        }

        invoiceItemRepository.saveAll(items);

        // Optional: populate the relationship for the response
        invoice.setItems(items);

        return invoiceMapper.toResponse(invoice);
    }

    @Override
    @Transactional
    public InvoiceResponse update(Long id, InvoiceRequest request) {
        log.info("update invoice");
        Invoice invoice = invoiceRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new AppManagementException(INVOICE_NOT_FOUND));

        // Update invoice header
        invoice.setPatientId(request.getPatientId());
        invoice.setAppointmentId(request.getAppointmentId());

        // Calculate Sub Total
        BigDecimal subTotal = request.getItems()
                .stream()
                .map(item -> item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Calculate VAT
        BigDecimal vatAmount = subTotal
                .multiply(request.getVat())
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // Calculate Discount
        BigDecimal discountAmount = subTotal
                .multiply(request.getDiscount())
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        // Calculate Total
        BigDecimal total = subTotal
                .add(vatAmount)
                .subtract(discountAmount);

        invoice.setSubTotal(subTotal);
        invoice.setVat(vatAmount);
        invoice.setDiscount(discountAmount);
        invoice.setTotal(total);
        invoice.setUpdatedAt(LocalDateTime.now(ZoneId.systemDefault()));
        invoiceRepository.save(invoice);

        // Delete old items
        invoiceItemRepository.deleteByInvoiceId(invoice.getId());
        // Create new items
        List<InvoiceItem> items = new ArrayList<>();

        for (InvoiceItemRequest itemRequest : request.getItems()) {
            InvoiceItem item = new InvoiceItem();
            item.setInvoiceId(invoice.getId());
            item.setDescription(itemRequest.getDescription());
            item.setQuantity(itemRequest.getQuantity());
            item.setUnitPrice(itemRequest.getUnitPrice());
            item.setTotal(
                    itemRequest.getUnitPrice()
                            .multiply(BigDecimal.valueOf(itemRequest.getQuantity()))
            );

            items.add(item);
        }

        invoiceItemRepository.saveAll(items);

        // Build response
        InvoiceResponse response = invoiceMapper.toResponse(invoice);

        response.setItems(
                items.stream()
                        .map(invoiceItemMapper::toResponse)
                        .toList()
        );

        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceResponse findById(Long id) {
        Invoice invoice =
                invoiceRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new AppManagementException(INVOICE_NOT_FOUND));

        return invoiceMapper.toResponse(invoice);

    }

    @Override
    public void delete(Long id) {
        log.info("delete invoice");
        Invoice invoice =
                invoiceRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new AppManagementException(INVOICE_NOT_FOUND));

        invoice.setDeleted(true);

        invoiceRepository.save(invoice);

    }

    @Override
    public PageResponse<InvoiceResponse> search(InvoiceSearchRequest request, int page, int size, String sortBy, String direction) {
        log.info("search invoice");

        Sort sort = direction.equalsIgnoreCase(DESC)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Invoice> invoices =
                invoiceRepository.findAll(invoiceSpecification.search(request), pageable);

        return PageResponse.<InvoiceResponse>builder()
                .content(
                        invoices.stream()
                                .map(invoiceMapper::toResponse)
                                .toList()
                )
                .page(page)
                .size(size)
                .totalElements(invoices.getTotalElements())
                .totalPages(invoices.getTotalPages())
                .first(invoices.isFirst())
                .last(invoices.isLast())
                .build();
    }

    private String generateInvoiceNumber() {
        long count = invoiceRepository.count() + 1;
        return String.format("INV-%06d", count);
    }

}