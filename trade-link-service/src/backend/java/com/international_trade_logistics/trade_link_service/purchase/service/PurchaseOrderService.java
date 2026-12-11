package com.international_trade_logistics.trade_link_service.purchase.service;

import com.international_trade_logistics.trade_link_service.purchase.dto.PurchaseOrderRequest;
import com.international_trade_logistics.trade_link_service.purchase.dto.PurchaseOrderResponse;
import com.international_trade_logistics.trade_link_service.purchase.enum_status.PurchaseOrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PurchaseOrderService
{
   PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request);

    PurchaseOrderResponse getPurchaseOrder(Long id);

    Page<PurchaseOrderResponse> getPurchaseOrders(Pageable pageable);

    PurchaseOrderResponse updatePurchaseOrder(Long id, PurchaseOrderRequest request);

    String deletePurchaseOrder(Long id);

    PurchaseOrderResponse approvePurchaseOrder(Long id);

    PurchaseOrderResponse rejectPurchaseOrder(Long id);

    Page<PurchaseOrderResponse> searchPurchaseOrders(String keyword, int page, int size);

    Page<PurchaseOrderResponse> getPurchaseOrdersByStatus(PurchaseOrderStatus status, int page, int size);
}
