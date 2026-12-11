package com.international_trade_logistics.trade_link_service.inventory.entity;

import com.international_trade_logistics.trade_link_service.product.entity.Product;
import jakarta.persistence.*;
import lombok.*;
import org.aspectj.bridge.IMessage;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Inventory
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @JoinColumn(name = "available_quantity")
    private Integer availableQuantity;

    @JoinColumn(name = "last_updated")
    private LocalDateTime lastUpdated;

}