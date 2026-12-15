package com.international_trade_logistics.trade_link_service.invoice.entity;

import com.international_trade_logistics.trade_link_service.product.entity.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "invoice_item")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceItem
{

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;

      @ManyToOne    // MANY ITEMS CAN HAVE ONE INVOICE
      @JoinColumn(name = "invoice_id")
      private Invoice invoice;

      @ManyToOne   // MANY ITEMS CAN HAVE ONE PRODUCT
      @JoinColumn(name = "product_id")
      private Product product;

      private Integer quantity;

      private BigDecimal unitPrice;

      private BigDecimal lineTotal;
}