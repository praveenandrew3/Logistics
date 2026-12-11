package com.international_trade_logistics.trade_link_service.inventory.entity;

import com.international_trade_logistics.trade_link_service.product.entity.Product;
import com.international_trade_logistics.trade_link_service.supplier.entity.Supplier;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "good_receipt")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoodProductReceipt
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "receipt_number")
    private String receiptNumber;

    @NotNull(message = "Purchase Order Id is required")
    private Long purchaseOrderId;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;


    @JoinColumn(name = "ordered_quantity")
    private Integer orderedQuantity;

    @JoinColumn(name = "received_quatity")
    private Integer receivedQuantity;

    @JoinColumn(name = "damaged_quantity")
    private Integer damagedQuantity;

    @JoinColumn(name = "missing_quantity")
    private Integer missingQuantity;

    @JoinColumn(name = "available_quantity")
    private Integer currentGoodProduct;

    @JoinColumn(name = "warehouse_name")
    private String warehouseName;

    @JoinColumn(name = "warehouse_address")
    private String warehouseAddress;

    @JoinColumn(name = "remarks")
    private String remarks;

    @JoinColumn(name = "received_date")
    private LocalDateTime lastUpdated;
}
