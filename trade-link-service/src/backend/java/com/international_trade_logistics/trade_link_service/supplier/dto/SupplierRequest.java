package com.international_trade_logistics.trade_link_service.supplier.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SupplierRequest
{
    @NotBlank(message = "Supplier Code can't be empty")
    @Schema(description = "Supplier Code", example = "SUP001,SUP002")
    private String supplierCode;

    @NotBlank(message = "Supplier Name must be required")
    private String supplierName;

    @NotBlank(message = "Country must be required")
    private String country;


    private String contactPerson;

    @Email(message = "Invalid email address")
    private String email;

    @NotBlank(message = "Phone Number can't be empty")
    private String phoneNumber;

    private String address;
}
