package com.international_trade_logistics.trade_link_service.purchase.dto;

import com.international_trade_logistics.trade_link_service.purchase.enum_status.PurchaseOrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PurchaseOrderResponse {

    private Long id;

    private String poNumber;

    private String supplierCode;

    private String supplierName;

    private String productCode;

    private String productName;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalAmount;

    private PurchaseOrderStatus status;

    private String remarks;

    private LocalDateTime orderDate;

}
