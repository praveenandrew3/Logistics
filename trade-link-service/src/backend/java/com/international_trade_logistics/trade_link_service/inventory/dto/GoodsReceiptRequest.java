package com.international_trade_logistics.trade_link_service.inventory.dto;

// When warehouse receives goods.

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class GoodsReceiptRequest
{
    @NotNull(message = "Purchase Order Id is required")
    private Long purchaseOrderId;

    @NotNull(message = "Received Quantity is required")
    private Integer receivedQuantity;

    @NotNull(message = "Damaged Quantity is required")
    private Integer damagedQuantity;

    @NotNull(message = "Missing Quantity is required")
    private Integer missingQuantity;

    @NotNull(message = "Available Quantity is required")
    private Integer availableQuantity;

    @NotBlank(message = "WareHouseName is Required")
    private String warehouseName;

    @NotBlank(message = "WareHouseAddress is required")
    private String warehouseAddress;

}
