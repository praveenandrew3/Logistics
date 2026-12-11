package com.international_trade_logistics.trade_link_service.supplier.controller;

import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierRequest;
import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.international_trade_logistics.trade_link_service.supplier.service.SupplierServiceImplementation;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/suppliers")
@Tag(name = "Supplier API", description = "All API's for Supplier - Create, Get, Update, Delete")
public class SupplierController
{
    private final SupplierServiceImplementation supplierServiceImplementation;

    @PostMapping
    public ResponseEntity<String> createSupplierForDataBase(@Valid @RequestBody SupplierRequest supplierRequest)
    {
        return ResponseEntity.status(200).body(supplierServiceImplementation.createSupplier(supplierRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SupplierResponse> getSupplierFromDB(@PathVariable(name = "id") Long id)
    {
         return ResponseEntity.status(HttpStatus.OK).body(supplierServiceImplementation.getSupplier(id));
    }

    @GetMapping
    @Operation(summary = "GET ALL PRODUCTS ",description = "This API Will Return Page by Page (3 Products in Single Page) from DataBase")
    public ResponseEntity<Page<SupplierResponse>> getSuppliers(
                                                   @PageableDefault(size = 3) Pageable pageable)
    {
        return ResponseEntity.status(200).body(supplierServiceImplementation.getAllSuppliers(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTheSupplier(@PathVariable(name = "id") Long id,
                                                    @RequestBody SupplierRequest request)
    {
        return ResponseEntity.ok(supplierServiceImplementation.updateSupplier(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTheSupplier(@PathVariable(name = "id") Long id)
    {
          return  ResponseEntity.ok(supplierServiceImplementation.deleteSupplier(id));
    }

    @GetMapping("/search")
    @Operation(summary = "SEARCH BY SUPPLIER NAME OR SUPPLIER CODE ")
    public ResponseEntity<Page<SupplierResponse>> searchSupplier(@RequestParam(name = "keyword") String keyword,
                                                                 @PageableDefault(size = 5) Pageable pageable)
    {
         return ResponseEntity.status(HttpStatus.OK).body(supplierServiceImplementation.searchSupplier(keyword,pageable));
    }

     @GetMapping("/count")
     @Operation(summary = "COUNT THE ACTIVE SUPPLIER ")
     public ResponseEntity<Long> getCountSupplierStatus(@Parameter(description = "Enter Supplier Status")
              @RequestParam(name = "status") String status)
     {
          return ResponseEntity.ok(supplierServiceImplementation.getCountSupplierCode(status));
     }
}