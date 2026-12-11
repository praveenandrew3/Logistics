package com.international_trade_logistics.trade_link_service.supplier.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name ="supplier")
public class Supplier
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,name = "supplier_code")
    private String supplierCode;

    @Column(nullable = false,name = "supplier_name")
    private String supplierName;

    @Column(nullable = false)
    private String country;

    @Column(name = "contact_person")
    private String contactPerson;

    @Column(unique = true)
    private String email;

    @Column(unique = true,name = "phone_number")
    private String phoneNumber;

    private String address;

    private String status;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;


}
