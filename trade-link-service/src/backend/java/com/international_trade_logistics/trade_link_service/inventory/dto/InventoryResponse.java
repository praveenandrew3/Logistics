package com.international_trade_logistics.trade_link_service.inventory.dto;

import com.international_trade_logistics.trade_link_service.product.entity.Product;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class InventoryResponse
{
     private Long id;

     private long availableQuantity;

     private String productName;

     private String description;

     private LocalDateTime lastUpdated;
}
