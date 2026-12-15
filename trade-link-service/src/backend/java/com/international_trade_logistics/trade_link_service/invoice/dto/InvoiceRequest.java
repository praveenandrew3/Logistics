package com.international_trade_logistics.trade_link_service.invoice.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InvoiceRequest
{
    @NotNull(message = "Sales Order Id is required")
    private Long salesOrderId;
}