package com.international_trade_logistics.trade_link_service.customer.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "customer")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JoinColumn(name = "customer_code")
    private String customerCode;

    @JoinColumn(name = "customer_name")
    private String customerName;

    @JoinColumn(name = "company_name")
    private String companyName;

    private String email;

    @JoinColumn(name = "phone_number")
    private String phoneNumber;

    private String address;

    private String status;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

}
