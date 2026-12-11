package com.international_trade_logistics.trade_link_service.purchase.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Data
public class PurchaseOrderRequest
{

    @NotNull(message = "Supplier Id Can't be empty")
    private Long supplierId;

    @NotNull(message = "Product Id can't be empty")
    private Long productId;

    @NotNull(message = "Null value can't accept")
    private Integer quantity;

    @NotNull(message = "Null value can't accept")
    private BigDecimal unitPrice;

    private String remarks;

}
