package com.international_trade_logistics.trade_link_service.customer.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerResponse
{
    private Long id;

    private String customerCode;

    private String customerName;

    private String companyName;

    private String email;

    private String phoneNumber;

    private String address;

    private String status;
}
