package com.international_trade_logistics.trade_link_service.sales.controller;

import com.international_trade_logistics.trade_link_service.sales.dto.ApiResponse;
import com.international_trade_logistics.trade_link_service.sales.dto.SalesOrderRequest;
import com.international_trade_logistics.trade_link_service.sales.dto.SalesOrderResponse;
import com.international_trade_logistics.trade_link_service.sales.entity.SalesOrder;
import com.international_trade_logistics.trade_link_service.sales.service.SalesOrderServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/sales-orders")
public class SalesController
{
    private final SalesOrderServiceImpl salesOrderServiceImpl;

    @PostMapping
    @Operation(summary = "SENT THE DATA TO THE DB")
    public ResponseEntity<ApiResponse<SalesOrderResponse>> createSalesOrder(@Valid @RequestBody SalesOrderRequest salesOrderRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,
                "Data Successfully Saved on DB",salesOrderServiceImpl.createSalesOrder(salesOrderRequest), LocalDateTime.now()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "FETCH THE DATA BY THE sales order BY ID")
    public ResponseEntity<ApiResponse<SalesOrderResponse>> getSalesOrder(@PathVariable Long id)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true,
                "Successfully Fetch the data by sales id ",salesOrderServiceImpl.getSalesOrder(id), LocalDateTime.now()));
    }

    @GetMapping
    @Operation(summary = "FETCH ALL SALES ORDER DATA")
    public ResponseEntity<ApiResponse<Page<SalesOrderResponse>>> getAllSalesOrder(@PageableDefault(size = 5)
                                                                                      Pageable pageable)
    {
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,
                "Successfully Fetch all data from db",salesOrderServiceImpl.getAllSalesOrders(pageable),LocalDateTime.now()));
    }

    @PutMapping("update/{id}")
    @Operation(summary = "UPDATE THE SALES ORDER ")
    public ResponseEntity<ApiResponse<SalesOrderResponse>> updateSalesOrder(@PathVariable Long id,
                                                                            @RequestBody SalesOrderRequest obj)
    {
        return ResponseEntity.status(200).body(new ApiResponse<>(true,
                "Updated Successfully ",salesOrderServiceImpl.updateSalesOrder(id,obj),
                LocalDateTime.now()));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "DELETE THE SALES ORDER BY ID")
    public ResponseEntity<ApiResponse> deleteSaleOrder(@PathVariable Long id)
    {
        salesOrderServiceImpl.deleteSalesOrder(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>(true,"Deleted Sucessfully",
                null,LocalDateTime.now()));
    }
}