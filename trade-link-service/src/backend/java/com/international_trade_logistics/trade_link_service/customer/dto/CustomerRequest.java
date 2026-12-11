package com.international_trade_logistics.trade_link_service.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CustomerRequest
{
    @NotBlank(message = "Customer Name is required")
    private String customerName;


    private String companyName;

    @Email(message = "Invalid email format")
    private String email;

    @NotNull(message = "phone no can't be empty")
    private String phoneNumber;

    private String address;
}
