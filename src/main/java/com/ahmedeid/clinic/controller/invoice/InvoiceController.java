package com.ahmedeid.clinic.controller.invoice;

import com.ahmedeid.clinic.dto.common.ApiResponse;
import com.ahmedeid.clinic.dto.invoice.request.InvoiceRequest;
import com.ahmedeid.clinic.dto.invoice.request.InvoiceSearchRequest;
import com.ahmedeid.clinic.dto.invoice.response.InvoiceResponse;
import com.ahmedeid.clinic.dto.page.response.PageResponse;
import com.ahmedeid.clinic.service.invoice.InvoiceService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.ahmedeid.clinic.constant.app_constant.AppConstant.SECURITY_REQUIREMENT;
import static com.ahmedeid.clinic.constant.messages.message.OtherMessage.SUCCESS;
import static com.ahmedeid.clinic.constant.routes.invoice.InvoiceRoute.*;

@RestController
@RequestMapping(BASE)
@RequiredArgsConstructor
@Tag(name = TAG)
@SecurityRequirement(name = SECURITY_REQUIREMENT)
public class InvoiceController {

    private final InvoiceService service;

    @PostMapping
    public ResponseEntity<ApiResponse<InvoiceResponse>> create(
            @Valid @RequestBody InvoiceRequest request){

        return ResponseEntity.ok(
                ApiResponse.<InvoiceResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.create(request))
                        .build());

    }

    @PutMapping(BY_ID)
    public ResponseEntity<ApiResponse<InvoiceResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody InvoiceRequest request){

        return ResponseEntity.ok(
                ApiResponse.<InvoiceResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.update(id,request))
                        .build());

    }

    @DeleteMapping(BY_ID)
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long id){
        service.delete(id);

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data("Invoice deleted successfully")
                        .build());
    }

    @GetMapping(BY_ID)
    public ResponseEntity<ApiResponse<InvoiceResponse>> findById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                ApiResponse.<InvoiceResponse>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.findById(id))
                        .build());
    }

    @PostMapping(INVOICE_SEARCH)
    public ResponseEntity<ApiResponse<PageResponse<InvoiceResponse>>> search(
            @RequestBody InvoiceSearchRequest request,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size,
            @RequestParam(defaultValue="invoiceDate") String sortBy,
            @RequestParam(defaultValue="desc") String direction){

        return ResponseEntity.ok(
                ApiResponse.<PageResponse<InvoiceResponse>>builder()
                        .success(true)
                        .message(SUCCESS)
                        .data(service.search(request, page, size, sortBy, direction))
                        .build());
    }

}