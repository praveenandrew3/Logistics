package com.international_trade_logistics.trade_link_service.invoice.dto;

import com.international_trade_logistics.trade_link_service.invoice.enum_status.InvoiceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvoiceResponse
{
    private Long id;

    private String invoiceNumber;

    private String salesOrderNumber;

    private String customerName; // Only Name!

    private String customerCode;

    private BigDecimal totalAmount;

    private InvoiceStatus status;       // PAID, PENDING...

    private LocalDateTime invoiceDate;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    private List<InvoiceItemResponse> items;
}
