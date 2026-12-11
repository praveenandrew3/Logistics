package com.international_trade_logistics.trade_link_service.sales.dto;

import com.international_trade_logistics.trade_link_service.sales.enum_status.SalesOrderStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class SalesOrderResponse
{

    private Long id;

    private String soNumber;

    private String customerCode;

    private String customerName;

    private String productCode;

    private String productName;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalAmount;

    private SalesOrderStatus status;

    private LocalDateTime orderDate;
}
