package com.international_trade_logistics.trade_link_service.purchase.service;


import com.international_trade_logistics.trade_link_service.exception.*;
import com.international_trade_logistics.trade_link_service.product.entity.Product;
import com.international_trade_logistics.trade_link_service.product.repository.ProductRepository;
import com.international_trade_logistics.trade_link_service.purchase.dto.PurchaseOrderRequest;
import com.international_trade_logistics.trade_link_service.purchase.dto.PurchaseOrderResponse;
import com.international_trade_logistics.trade_link_service.purchase.entity.PurchaseOrder;
import com.international_trade_logistics.trade_link_service.purchase.enum_status.PurchaseOrderStatus;
import com.international_trade_logistics.trade_link_service.purchase.repository.PurchaseOrderRepository;
import com.international_trade_logistics.trade_link_service.supplier.entity.Supplier;
import com.international_trade_logistics.trade_link_service.supplier.repository.SupplierRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PurchaseOrderServiceImpl implements PurchaseOrderService
{
    private final PurchaseOrderRepository purchaseOrderRepository;

    private final SupplierRepository supplierRepository;

    private final ProductRepository productRepository;


    @Override
    public PurchaseOrderResponse createPurchaseOrder(PurchaseOrderRequest request)
    {
        Supplier supplier = supplierRepository.findById(request.getSupplierId())
                        .orElseThrow(() -> new SupplierNotFoundException("Supplier Not Found"));

        Product product = productRepository.findById(request.getProductId())
                        .orElseThrow(() -> new ProductNotFoundException("Product Not Found"));

       if(purchaseOrderRepository.existsByProduct_idAndSupplier_id(request.getProductId(),request.getSupplierId()))
       {
            throw new PurchaseAlreadyOrderSameSupplier(
                    "Management Already Order the Product same Supplier! Please Confirm with  your Managements");
       }

        PurchaseOrder purchaseOrder = PurchaseOrder.builder()
                .poNumber(generatePoNumber())
                .supplier(supplier)
                .product(product)
                .quantity(request.getQuantity())
                .unitPrice(request.getUnitPrice())
                .totalAmount(calculateTotalAmount(request.getUnitPrice(),request.getQuantity()))
                .remarks(request.getRemarks())
                .status(PurchaseOrderStatus.PENDING_APPROVAL)
                .createdDate(LocalDateTime.now())
                .orderDate(LocalDateTime.now())
                .build();

        purchaseOrder = purchaseOrderRepository.save(purchaseOrder);

        return map(purchaseOrder);

    }

    @Override
    public PurchaseOrderResponse getPurchaseOrder(Long id)
    {
        PurchaseOrder purchaseOrder = purchaseOrderRepository
                        .findById(id).orElseThrow(() -> new PurchaseOrderNotFoundException(
                                        "Purchase Order Not Found : " + id));

        return map(purchaseOrder);
    }

    @Override
    public Page<PurchaseOrderResponse> getPurchaseOrders(Pageable pageable)
    {
        return purchaseOrderRepository.findAll(pageable).map(this::map);
    }


    @Override
    public PurchaseOrderResponse updatePurchaseOrder(Long id, PurchaseOrderRequest request)
    {
        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(id)
                        .orElseThrow(() -> new PurchaseOrderNotFoundException("Purchase Order Not Found"));
        if (purchaseOrder.getStatus() == PurchaseOrderStatus.APPROVED)
        {
            throw new PurchaseOrderUpdateNotAllowedException("Approved Purchase Order Cannot Be Updated");
        }

        Supplier supplier = supplierRepository.findById(
                                request.getSupplierId())
                        .orElseThrow(() -> new SupplierNotFoundException("Supplier Not Found"));

        Product product = productRepository.findById(request.getProductId())
                        .orElseThrow(() -> new ProductNotFoundException("Product Not Found"));

        purchaseOrder.setSupplier(supplier);
        purchaseOrder.setProduct(product);
        purchaseOrder.setQuantity(request.getQuantity());
        purchaseOrder.setUnitPrice(request.getUnitPrice());
        purchaseOrder.setTotalAmount(calculateTotalAmount(request.getUnitPrice(),request.getQuantity()));
        purchaseOrder.setRemarks(request.getRemarks());
        purchaseOrder.setUpdatedDate(LocalDateTime.now());
        purchaseOrder = purchaseOrderRepository.save(purchaseOrder);

        return map(purchaseOrder);
    }

    @Override
    public String deletePurchaseOrder(Long id)
    {
        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(id)
                .orElseThrow(() -> new PurchaseOrderNotFoundException("Purchase Order Not Found"));
        purchaseOrderRepository.delete(purchaseOrder);

        if (purchaseOrder.getStatus() == PurchaseOrderStatus.APPROVED)
        {
            throw new PurchaseOrderUpdateNotAllowedException("Approved Purchase Order Cannot Be Deleted");
        }
        System.out.println(purchaseOrder.getStatus());
        return "Deleted Successfully";
    }


    @Override
    public PurchaseOrderResponse approvePurchaseOrder(Long id)
    {

        PurchaseOrder purchaseOrder = purchaseOrderRepository
                        .findById(id).orElseThrow(() -> new PurchaseOrderNotFoundException(
                                        "Purchase Order Not Found"));

        if (purchaseOrder.getStatus() != PurchaseOrderStatus.PENDING_APPROVAL)
        {
            throw new PurchaseOrderOperationNotAllowedException(
                    "Only PENDING_APPROVAL orders can be approved");
        }

        purchaseOrder.setStatus(PurchaseOrderStatus.APPROVED);

        purchaseOrder.setUpdatedDate(LocalDateTime.now());

        purchaseOrder = purchaseOrderRepository.save(purchaseOrder);

        return map(purchaseOrder);
    }

    @Override public PurchaseOrderResponse rejectPurchaseOrder(Long id)
    {
        PurchaseOrder purchaseOrder = purchaseOrderRepository
                .findById(id) .orElseThrow(() -> new PurchaseOrderNotFoundException("Purchase Order Not Found"));

        if (purchaseOrder.getStatus() != PurchaseOrderStatus.PENDING_APPROVAL)
        {
            throw new PurchaseOrderOperationNotAllowedException(
                    "Only PENDING_APPROVAL orders can be rejected");
        }

        purchaseOrder.setStatus(PurchaseOrderStatus.REJECTED);

        purchaseOrder.setUpdatedDate(LocalDateTime.now());

        purchaseOrder = purchaseOrderRepository.save(purchaseOrder);

        return map(purchaseOrder);
    }

    @Override
    public Page<PurchaseOrderResponse> searchPurchaseOrders(String keyword, int page, int size)
    {
        Pageable pageable = PageRequest.of(page, size);
        return purchaseOrderRepository.findByPoNumberContainingIgnoreCase(keyword, pageable).map(this::map);
    }

    @Override
    public Page<PurchaseOrderResponse> getPurchaseOrdersByStatus(PurchaseOrderStatus status, int page, int size)
    {

        Pageable pageable = PageRequest.of(page, size);

        return purchaseOrderRepository.findByStatus(status, pageable).map(this::map);
    }


    public BigDecimal calculateTotalAmount(BigDecimal price, Integer quantity)
    {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    private String generatePoNumber()
    {
        long count = purchaseOrderRepository.count() + 1;
        return String.format("PO%010d", count);
    }

    public PurchaseOrderResponse map(PurchaseOrder obj)
    {
            PurchaseOrderResponse response = PurchaseOrderResponse.builder()
                    .id(obj.getId())
                    .poNumber(obj.getPoNumber())
                    .supplierCode(obj.getSupplier().getSupplierCode())
                    .supplierName(obj.getSupplier().getSupplierName())
                    .productCode(obj.getProduct().getProductCode())
                    .productName(obj.getProduct().getProductName())
                    .quantity(obj.getQuantity())
                    .unitPrice(obj.getUnitPrice())
                    .totalAmount(obj.getTotalAmount())
                    .status(obj.getStatus())
                    .remarks(obj.getRemarks())
                    .orderDate(obj.getOrderDate())
                    .build();

            return response;
    }
}