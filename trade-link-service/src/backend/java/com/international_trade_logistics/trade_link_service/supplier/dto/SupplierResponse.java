package com.international_trade_logistics.trade_link_service.supplier.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SupplierResponse
{
    private Long id;

    private String supplierCode;

    private String supplierName;

    private String country;

    private String contractPerson;

    private String email;

    private String phoneNumber;

    private String address;

    private String status;

}
