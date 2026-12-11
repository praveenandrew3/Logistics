package com.international_trade_logistics.trade_link_service.inventory.controller;

import com.international_trade_logistics.trade_link_service.inventory.dto.ApiResponse;
import com.international_trade_logistics.trade_link_service.inventory.dto.GoodsReceiptRequest;
import com.international_trade_logistics.trade_link_service.inventory.dto.GoodsReceiptProductResponse;
import com.international_trade_logistics.trade_link_service.inventory.dto.InventoryResponse;
import com.international_trade_logistics.trade_link_service.inventory.service.InventoryServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/inventory")
public class InventoryController
{
     private final InventoryServiceImpl inventoryServiceImpl;

    @PostMapping("/receive")
    @Operation(summary = "SUBMIT THE RECORDS TO THE DB WITH FIELDS ")
    public ResponseEntity<ApiResponse> receiveInventory(@Valid @RequestBody GoodsReceiptRequest request)
    {
         GoodsReceiptProductResponse result =  inventoryServiceImpl.receiveGoods(request);
         return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse(true,"Inventory Stored Successfully",result,null,LocalDateTime.now()));
    }

    @GetMapping("/{inventoryId}")
    @Operation(summary = "FETCH THE GOODS RECEIPT PRODUCT FROM DB ")
    public ResponseEntity<ApiResponse> getReceipt(@PathVariable Long inventoryId)
    {
        GoodsReceiptProductResponse result = inventoryServiceImpl.getReceipt(inventoryId);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse(true,"Successfully Fetch The Data",result,null,LocalDateTime.now()));
    }

    @GetMapping("/goodsreceiptproduct")
    @Operation(summary = "FETCH THE ALL RECEIPTS FROM DATABASE  ")
    public ResponseEntity<List<GoodsReceiptProductResponse>> getAllReceipt()
    {
        return ResponseEntity.ok(inventoryServiceImpl.getReceipts());
    }

    @GetMapping("/inventorystock/{id}")
    public ResponseEntity<ApiResponse> getInventoryById(@PathVariable long id)
    {
         InventoryResponse res = inventoryServiceImpl.getInventory(id);
         return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse(true,"Successfully Fetch The Data",null,res,LocalDateTime.now()));
    }


    @GetMapping
    @Operation(summary = "FETCH ALL INVENTORY FROM THE DB ")
    public ResponseEntity<List<InventoryResponse>> getInventories()
    {
        return ResponseEntity.ok(inventoryServiceImpl.getAllInventories());
    }
}