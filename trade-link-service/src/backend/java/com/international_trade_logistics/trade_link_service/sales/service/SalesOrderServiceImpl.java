package com.international_trade_logistics.trade_link_service.sales.service;

import com.international_trade_logistics.trade_link_service.customer.entity.Customer;
import com.international_trade_logistics.trade_link_service.customer.repository.CustomerRepository;
import com.international_trade_logistics.trade_link_service.exception.*;
import com.international_trade_logistics.trade_link_service.inventory.entity.Inventory;
import com.international_trade_logistics.trade_link_service.inventory.repository.InventoryRepository;
import com.international_trade_logistics.trade_link_service.product.entity.Product;
import com.international_trade_logistics.trade_link_service.product.repository.ProductRepository;
import com.international_trade_logistics.trade_link_service.sales.dto.SalesOrderRequest;
import com.international_trade_logistics.trade_link_service.sales.dto.SalesOrderResponse;
import com.international_trade_logistics.trade_link_service.sales.entity.SalesOrder;
import com.international_trade_logistics.trade_link_service.sales.enum_status.SalesOrderStatus;
import com.international_trade_logistics.trade_link_service.sales.repository.SalesOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SalesOrderServiceImpl implements SalesOrderService
{
    private final SalesOrderRepository salesOrderRepository;

    private final CustomerRepository customerRepository;

    private final ProductRepository productRepository;

    private final InventoryRepository inventoryRepository;

    @Override
    public SalesOrderResponse createSalesOrder(SalesOrderRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found"));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ProductNotFoundException("Product Not Found"));

        Inventory inventory = inventoryRepository.findByProduct_Id(request.getProductId())
                .orElseThrow(() -> new InventoryNotFoundException("Inventory Not Found or Currently Not Purchased"));

        if (inventory.getAvailableQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Insufficient Stock");
        }


        BigDecimal totalAmount = request.getUnitPrice().multiply(BigDecimal.valueOf(request.getQuantity()));

        // REDUCE THE STOCK
        inventory.setAvailableQuantity(inventory.getAvailableQuantity() - request.getQuantity());
        inventory.setLastUpdated(LocalDateTime.now());
        inventoryRepository.save(inventory);

        SalesOrder salesOrder = SalesOrder.builder()
                .customer(customer)
                .product(product)
                .quantity(request.getQuantity())
                .unitPrice(request.getUnitPrice())
                .totalAmount(totalAmount)
                .remarks(request.getRemarks())
                .status(SalesOrderStatus.CREATED)
                .orderDate(LocalDateTime.now())
                .createdDate(LocalDateTime.now())
                .build();

        salesOrder = salesOrderRepository.save(salesOrder);

        salesOrder.setSoNumber(String.format("SO%06d", salesOrder.getId()));

        salesOrder = salesOrderRepository.save(salesOrder);

        return map(salesOrder);
    }

    @Override
    public SalesOrderResponse getSalesOrder(Long id)
    {
        SalesOrder salesOrder = salesOrderRepository.findById(id).orElseThrow(
                                () -> new SalesOrderNotFoundException("Sales Order Not Found"));

        return map(salesOrder);
    }

    @Override
    public Page<SalesOrderResponse> getAllSalesOrders(Pageable pageable)
    {
        return salesOrderRepository.findAll(pageable).map(this::map);
    }

    @Override
    public SalesOrderResponse updateSalesOrder(Long id, SalesOrderRequest request) {
        SalesOrder salesOrder = salesOrderRepository.findById(id).orElseThrow(() ->
                new SalesOrderNotFoundException("Sales Order Not Found"));

        if (salesOrder.getStatus() != SalesOrderStatus.CREATED)
        {
            throw new SalesOrderOperationNotAllowedException(
                    "Sales Order Cannot Be Updated");
        }

        Inventory inventory = inventoryRepository.findByProduct_Id(request.getProductId())
                .orElseThrow(() -> new InventoryNotFoundException("Inventory Not Found"));

        // add the current sales quantity into inventory
        inventory.setAvailableQuantity(inventory.getAvailableQuantity() + salesOrder.getQuantity());

        if (inventory.getAvailableQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Insufficient Stock");
        }

        //reduce the request quantity to inventory quantity
        inventory.setAvailableQuantity(inventory.getAvailableQuantity() - request.getQuantity());
        inventory.setLastUpdated(LocalDateTime.now());
        inventoryRepository.save(inventory);

        // update the field

        salesOrder.setQuantity(request.getQuantity());
        salesOrder.setUnitPrice(request.getUnitPrice());
        salesOrder.setRemarks(request.getRemarks());
        salesOrder.setTotalAmount(request.getUnitPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
        salesOrder.setUpdatedDate(LocalDateTime.now());

        salesOrder = salesOrderRepository.save(salesOrder);
        return map(salesOrder);
    }


    @Override
    public void deleteSalesOrder(Long id) {
        SalesOrder salesOrder = salesOrderRepository.findById(id).orElseThrow(() ->
                new SalesOrderNotFoundException("Sales Order Not Found"));
        if (salesOrder.getStatus() != SalesOrderStatus.CREATED)
        {
            throw new SalesOrderOperationNotAllowedException("Sales Order Cannot Be Deleted");
        }
        salesOrderRepository.deleteById(id);
    }

    private SalesOrderResponse map(SalesOrder salesOrder)
    {
        return SalesOrderResponse.builder()
                .id(salesOrder.getId())
                .soNumber(salesOrder.getSoNumber())
                .customerCode(salesOrder.getCustomer().getCustomerCode())
                .customerName(salesOrder.getCustomer().getCustomerName())
                .productCode(salesOrder.getProduct().getProductCode())
                .productName(salesOrder.getProduct().getProductName())
                .quantity(salesOrder.getQuantity())
                .unitPrice(salesOrder.getUnitPrice())
                .totalAmount(salesOrder.getTotalAmount())
                .status(salesOrder.getStatus())
                .orderDate(salesOrder.getOrderDate())
                .build();
    }
}