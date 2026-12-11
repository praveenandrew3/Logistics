package com.international_trade_logistics.trade_link_service.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ApiResponse
{
    private boolean status;

    private String message;

    private GoodsReceiptProductResponse GoodsReceiptProductResponse;

    private InventoryResponse inventoryResponse;

    private LocalDateTime timestamp;
}
