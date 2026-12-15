package com.international_trade_logistics.trade_link_service.invoice.entity;

import com.international_trade_logistics.trade_link_service.customer.entity.Customer;
import com.international_trade_logistics.trade_link_service.invoice.enum_status.InvoiceStatus;
import com.international_trade_logistics.trade_link_service.sales.entity.SalesOrder;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "invoice")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Invoice
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String invoiceNumber; // stage 1

    @ManyToOne           // MANY INVOICE CAN HAVE ONE SALES ORDER ID
    @JoinColumn(name = "sales_order_id")
    private SalesOrder salesOrder;    // stage 1

    @ManyToOne          //  MANY INVOICE CAN HAVE ONE CUSTOMER.
    @JoinColumn(name = "customer_id")
    private Customer customer;  // stage 1

    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private InvoiceStatus status;   // stage 1

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL, orphanRemoval = true)  // ONE INVOICE HAS A MANY ITEMS
    private List<InvoiceItem> items;

    private LocalDateTime invoiceDate;   // stage 1

    private LocalDateTime createdDate;  // stage 1

    private LocalDateTime updatedDate;

    private String invoicePDF;
}