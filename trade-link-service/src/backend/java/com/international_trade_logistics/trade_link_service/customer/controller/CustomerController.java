package com.international_trade_logistics.trade_link_service.customer.controller;

import com.international_trade_logistics.trade_link_service.customer.dto.ApiResponse;
import com.international_trade_logistics.trade_link_service.customer.dto.CustomerRequest;
import com.international_trade_logistics.trade_link_service.customer.dto.CustomerResponse;
import com.international_trade_logistics.trade_link_service.customer.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customers")
public class CustomerController
{
    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@Valid @RequestBody CustomerRequest request)
    {
        CustomerResponse result = customerService.createCustomer(request);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,
                "The Customer Data Stored Successfully",result, LocalDateTime.now()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomer(@PathVariable Long id)
    {
        CustomerResponse result = customerService.getCustomer(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,
                "FETCH THE CUSTOMER BY CUSTOMER  ID ",result, LocalDateTime.now()));
    }

    @GetMapping
    @Operation(summary = "FETCH ALL CUSTOMER DATA FROM DATABASE")
    public ResponseEntity<ApiResponse<Page<CustomerResponse>>> getCustomers(@RequestParam(defaultValue = "0") int page,
                                                                            @RequestParam(defaultValue = "5") int size)
    {
        Page<CustomerResponse> result = customerService.getCustomers(page,size);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"FETCHED ALL CUSTOMER DATA FROM DB",
                result,LocalDateTime.now()));
    }

    @PutMapping("/{id}")
    @Operation(summary = "UPDATE THE CUSTOMER DATA BY CUSTOEMER ID")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomer(@PathVariable Long id,
                                                      @Valid @RequestBody CustomerRequest request)
    {
        CustomerResponse result = customerService.updateCustomer(id,request);

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,
                "UPDATE THE CUSTOMER DATA SUCCESSFULLY ",result, LocalDateTime.now()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "DELETE THE CUSTOMER BY CUSTOMER ID")
    public ResponseEntity<ApiResponse<CustomerResponse>> deleteCustomer(@PathVariable Long id)
    {
        customerService.deleteCustomer(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Successfully Deleted the customer Data from Db",
                null,LocalDateTime.now()));
    }

    // SEARCH
    @GetMapping("/search")
    @Operation(summary = "SEARCH THE CUSTOMER BY CUSTOMER NAME")
    public ResponseEntity<ApiResponse<Page<CustomerResponse>>> searchCustomer(@RequestParam String keyword,
                                                       @PageableDefault(size = 5) Pageable pageable)
    {
       Page<CustomerResponse>  res = customerService.searchCustomers(keyword,pageable);
       return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<Page<CustomerResponse>>(true,
               "Successfully Fetch the Customer Details by Customer Name",
               res,LocalDateTime.now()));
    }
}