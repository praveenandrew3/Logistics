package com.international_trade_logistics.trade_link_service.purchase.controller;

import com.international_trade_logistics.trade_link_service.purchase.dto.PurchaseOrderRequest;
import com.international_trade_logistics.trade_link_service.purchase.dto.PurchaseOrderResponse;
import com.international_trade_logistics.trade_link_service.purchase.enum_status.PurchaseOrderStatus;
import com.international_trade_logistics.trade_link_service.purchase.service.PurchaseOrderService;
import com.international_trade_logistics.trade_link_service.purchase.service.PurchaseOrderServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/purchase")
@RequiredArgsConstructor
public class PurchaseController
{
     private final PurchaseOrderServiceImpl purchaseOrderServiceImpl;

     @PostMapping
     public ResponseEntity<PurchaseOrderResponse> createPurchaseOrder(@Valid @RequestBody PurchaseOrderRequest purchaseOrderRequest)
     {
         return ResponseEntity.ok(purchaseOrderServiceImpl.createPurchaseOrder(purchaseOrderRequest));
     }

     @GetMapping("/{id}")
     @Operation(summary = "FETCH THE RECORDS FROM THE DATABASE BY ID ")
     public ResponseEntity<PurchaseOrderResponse> getPurchaseOrder(@PathVariable Long id)
     {
          return ResponseEntity.ok(purchaseOrderServiceImpl.getPurchaseOrder(id));
     }

     @GetMapping
     @Operation(summary = "FETCH ALL THE RECORDS FROM THE DATABASE  ")
     public ResponseEntity<Page<PurchaseOrderResponse>>
     getPurchaseOrders(@PageableDefault(size = 5) Pageable pageable)
     {
          return ResponseEntity.ok(purchaseOrderServiceImpl.getPurchaseOrders(pageable));
     }

     @PutMapping("/{id}")
     public ResponseEntity<PurchaseOrderResponse> updatePurchaseOrder(@PathVariable Long id, @RequestBody PurchaseOrderRequest request)
     {
          return ResponseEntity.ok(purchaseOrderServiceImpl.updatePurchaseOrder(id, request));
     }

     @DeleteMapping("/{id}")
     public ResponseEntity<String> deletePurchaseOrder(@PathVariable Long id)
     {
          return ResponseEntity.ok(purchaseOrderServiceImpl.deletePurchaseOrder(id));
     }

     @PatchMapping("/{id}/approve")
     @Operation(summary = "APPROVE THE PO NUMBER BY THE MANAGER")
     public ResponseEntity<PurchaseOrderResponse> approvePurchaseOrder(@PathVariable Long id)
     {
          return ResponseEntity.ok(purchaseOrderServiceImpl.approvePurchaseOrder(id));
     }

     @PatchMapping("/{id}/reject")
     @Operation(summary = "REJECT THE PO NUMBER BY MANAGER")
     public ResponseEntity<PurchaseOrderResponse> rejectPurchaseOrder(@PathVariable Long id)
     {
          return ResponseEntity.ok(purchaseOrderServiceImpl.rejectPurchaseOrder(id));
     }

     @GetMapping("/search")
     @Operation(summary = "SEARCH THE PURCHASE ORDER BY PO NUMBER ")
     public ResponseEntity<Page<PurchaseOrderResponse>> searchPurchaseOrders(@RequestParam String keyword,
                                                                             @RequestParam(defaultValue = "0") int page,
                                                                             @RequestParam(defaultValue = "10") int size)
     {

          return ResponseEntity.ok(purchaseOrderServiceImpl.searchPurchaseOrders(keyword, page, size));
     }

     @GetMapping("/status")
     @Operation(summary = "SEARCH THE PURCHASE ORDER BY STATUS [APPROVED OR REJECTED] ")
     public ResponseEntity<Page<PurchaseOrderResponse>> getByStatus(@RequestParam PurchaseOrderStatus status,
                                                                    @RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size)
     {
          return ResponseEntity.ok(purchaseOrderServiceImpl.getPurchaseOrdersByStatus(status, page, size));
     }
}