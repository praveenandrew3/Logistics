package com.international_trade_logistics.trade_link_service.customer.service;

import com.international_trade_logistics.trade_link_service.customer.dto.CustomerRequest;
import com.international_trade_logistics.trade_link_service.customer.dto.CustomerResponse;
import com.international_trade_logistics.trade_link_service.customer.entity.Customer;
import com.international_trade_logistics.trade_link_service.customer.repository.CustomerRepository;
import com.international_trade_logistics.trade_link_service.exception.CustomerAlreadyExistsException;
import com.international_trade_logistics.trade_link_service.exception.CustomerNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService
{
    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest request)
    {
        if(customerRepository.existsByEmail(request.getEmail()))
        {
            throw new CustomerAlreadyExistsException("Customer Already Exists");
        }

        Customer customer = Customer.builder()
                        .customerCode(generateReceiptNumber())
                        .customerName(request.getCustomerName())
                        .companyName(request.getCompanyName())
                        .email(request.getEmail())
                        .phoneNumber(request.getPhoneNumber())
                        .address(request.getAddress())
                        .status("ACTIVE")
                        .createdDate(LocalDateTime.now())
                        .build();

        customer = customerRepository.save(customer);

        return map(customer);
    }

    @Override
    public CustomerResponse getCustomer(Long id)
    {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));
        return map(customer);
    }

    @Override
    public Page<CustomerResponse> getCustomers(int page, int size)
    {
        Pageable pageable = PageRequest.of(page, size);
        return customerRepository.findAll(pageable).map(this::map);
    }

    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest request)
    {
        Customer customer = customerRepository.findById(id)
                        .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));

        customer.setCustomerName(request.getCustomerName());

        customer.setCompanyName(request.getCompanyName());

        customer.setEmail(request.getEmail());

        customer.setPhoneNumber(request.getPhoneNumber());

        customer.setAddress(request.getAddress());

        customer.setUpdatedDate(LocalDateTime.now());

        customer = customerRepository.save(customer);

        return map(customer);
    }

    @Override
    public void deleteCustomer(Long id)
    {
        Customer customer = customerRepository.findById(id)
                        .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));

        customerRepository.delete(customer);
    }


    @Override
    public Page<CustomerResponse> searchCustomers(String keyword, Pageable pageable)
    {

        Page<Customer> res =  customerRepository.findByCustomerNameContainingIgnoreCase(keyword,pageable);


        if(!res.isEmpty())
        {
            return customerRepository.findByCustomerNameContainingIgnoreCase(keyword, pageable)
                    .map(this::map);
        }
        throw new CustomerNotFoundException("Customer Not Found in the Database");
    }


    private CustomerResponse map(Customer customer)
    {
        return CustomerResponse.builder()
                .id(customer.getId())
                .customerCode(customer.getCustomerCode())
                .companyName((customer.getCompanyName()))
                .customerName(customer.getCustomerName())
                .email(customer.getEmail())
                .phoneNumber(customer.getPhoneNumber())
                .address(customer.getAddress())
                .status(customer.getStatus())
                .build();
    }

    private String generateReceiptNumber()
    {
        // example : CUST-A7B9X2K1
        String random = UUID.randomUUID().toString().replace("-", "").substring(0,5).toUpperCase();
        return "CUST-" + random;
    }
}
