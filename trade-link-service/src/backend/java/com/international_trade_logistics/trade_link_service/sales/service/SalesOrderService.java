package com.international_trade_logistics.trade_link_service.sales.service;

import com.international_trade_logistics.trade_link_service.sales.dto.SalesOrderRequest;
import com.international_trade_logistics.trade_link_service.sales.dto.SalesOrderResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SalesOrderService
{

    SalesOrderResponse createSalesOrder(SalesOrderRequest request);

    SalesOrderResponse getSalesOrder(Long id);

    Page<SalesOrderResponse> getAllSalesOrders(Pageable pageable);

    SalesOrderResponse updateSalesOrder(Long id, SalesOrderRequest request);

    void deleteSalesOrder(Long id);
}