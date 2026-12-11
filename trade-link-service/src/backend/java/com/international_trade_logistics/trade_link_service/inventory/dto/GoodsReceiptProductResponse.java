package com.international_trade_logistics.trade_link_service.inventory.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class GoodsReceiptProductResponse
{

    @NotNull(message = "Goods Product Id is required")
    private Long goodsProductId;

    @NotNull(message = "Supplier Id is required")
    private Long supplerId;

    @NotNull(message = "Product Id is required")
    private Long productId;

    @NotBlank(message = "Product Code can't be Blank")
    private String productCode;

    @NotBlank(message = "Product Name can't be Blank")
    private String productName;


    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be greater than zero")
    private Integer availableQuantity;

    private String remarks;
    @NotNull(message = "Unit Price is required")
    @DecimalMin(value = "0.01", message = "Unit Price must be greater than zero")
    private BigDecimal unitPrice;

    private String wareHouseName;

    private String wareHouseLocation;

    private LocalDateTime lastUpdated;

}