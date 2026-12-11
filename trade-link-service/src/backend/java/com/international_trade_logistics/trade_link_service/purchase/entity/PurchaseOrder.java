package com.international_trade_logistics.trade_link_service.purchase.entity;

import com.international_trade_logistics.trade_link_service.product.entity.Product;
import com.international_trade_logistics.trade_link_service.purchase.enum_status.PurchaseOrderStatus;
import com.international_trade_logistics.trade_link_service.supplier.entity.Supplier;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "purchase_order")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PurchaseOrder
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String poNumber;

    @ManyToOne
    @JoinColumn(name = "supplier_id", nullable = true)
    private Supplier supplier;

    @ManyToOne
    @JoinColumn(name = "product_id")  // foreign key name

    private Product product;


    private Integer quantity;


    private BigDecimal unitPrice;

    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private PurchaseOrderStatus status;

    private String remarks;

    private LocalDateTime orderDate;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;
}
