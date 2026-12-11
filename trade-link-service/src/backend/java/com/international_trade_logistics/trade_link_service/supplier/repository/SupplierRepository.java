package com.international_trade_logistics.trade_link_service.supplier.repository;

import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierResponse;
import com.international_trade_logistics.trade_link_service.supplier.entity.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier,Long>
{
    boolean existsBySupplierCode(String code);

    boolean existsById(Long id);

    Long countByStatus(String statusName);

    Page<Supplier> findBySupplierNameContainingIgnoreCaseOrSupplierCodeContainingIgnoreCase(
            String supplierName,String supplierCode, Pageable pageable);

}