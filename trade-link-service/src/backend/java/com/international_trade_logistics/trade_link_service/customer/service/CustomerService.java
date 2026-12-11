package com.international_trade_logistics.trade_link_service.customer.service;

import com.international_trade_logistics.trade_link_service.customer.dto.CustomerRequest;
import com.international_trade_logistics.trade_link_service.customer.dto.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CustomerService
{
    CustomerResponse createCustomer(CustomerRequest request);

   CustomerResponse getCustomer(Long id);

    Page<CustomerResponse> getCustomers(int page, int size);

   CustomerResponse updateCustomer(Long id, CustomerRequest request);

   void deleteCustomer(Long id);

    Page<CustomerResponse> searchCustomers(String keyword, Pageable pageable);
}
