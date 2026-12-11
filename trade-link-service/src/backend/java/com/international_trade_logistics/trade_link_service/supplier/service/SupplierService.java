package com.international_trade_logistics.trade_link_service.supplier.service;

import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierRequest;
import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplierService
{
    String createSupplier(SupplierRequest req);

    SupplierResponse getSupplier(Long id);

    Page<SupplierResponse> getAllSuppliers(Pageable pageable);

    String updateSupplier(long id,SupplierRequest req);

    String deleteSupplier(long id);

    Page<SupplierResponse> searchSupplier(String keyword,Pageable pageable);

}
