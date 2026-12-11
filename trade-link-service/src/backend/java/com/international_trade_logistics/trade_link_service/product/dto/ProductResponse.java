package com.international_trade_logistics.trade_link_service.product.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductResponse
{

    private String productName;

    private String categoryName;

    private String description;

    private BigDecimal unitPrice;

    private String productCode;

    private Boolean active;

    private String imageUrl;
}
