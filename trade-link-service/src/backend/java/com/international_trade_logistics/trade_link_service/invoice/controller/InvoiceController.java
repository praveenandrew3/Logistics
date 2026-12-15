package com.international_trade_logistics.trade_link_service.invoice.controller;

import com.international_trade_logistics.trade_link_service.invoice.dto.InvoiceRequest;
import com.international_trade_logistics.trade_link_service.invoice.dto.InvoiceResponse;
import com.international_trade_logistics.trade_link_service.invoice.enum_status.InvoiceStatus;
import com.international_trade_logistics.trade_link_service.invoice.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/invoices")
@Tag(name = "Invoice API", description = "All API's for Invoice - Create, Get, Update, Delete")
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping
    @Operation(summary = "POST THE INVOICE OF THE SALESORDER NUMBER")
    public ResponseEntity<InvoiceResponse> createInvoice(@Valid @RequestBody InvoiceRequest request)
    {
        return ResponseEntity.ok(invoiceService.createInvoice(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "GET THE INVOICE BY INVOICE ID ")
    public ResponseEntity<InvoiceResponse> getInvoice(@PathVariable Long id)
    {
        return ResponseEntity.ok(invoiceService.getInvoice(id));
    }

    @GetMapping
    @Operation(summary = "GET ALL THE INVOICE")
    public ResponseEntity<List<InvoiceResponse>> getInvoices(@RequestParam(defaultValue = "0") int page,
                                                             @RequestParam(defaultValue = "10") int size)
    {
        return ResponseEntity.ok(invoiceService.getInvoices(page, size));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "DELETE THE INVOICE BY INVOICE ID ")
    public ResponseEntity<String> deleteInvoice(@PathVariable Long id)
    {
        return ResponseEntity.ok(invoiceService.deleteInvoice(id));
    }

    @GetMapping("/searchByStatus")
    public ResponseEntity<List<InvoiceResponse>> search(@RequestParam String status,
                                                        @PageableDefault(size = 5) Pageable pageable)
    {
          InvoiceStatus enumStatus =   InvoiceStatus.valueOf(status.toUpperCase());
           return ResponseEntity.ok(invoiceService.searchInvoice(enumStatus,pageable));
    }
}