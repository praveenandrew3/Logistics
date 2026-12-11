package com.international_trade_logistics.trade_link_service.sales.repository;

import com.international_trade_logistics.trade_link_service.sales.entity.SalesOrder;
import com.international_trade_logistics.trade_link_service.sales.enum_status.SalesOrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SalesOrderRepository extends JpaRepository<SalesOrder, Long>
{
    Optional<SalesOrder> findBySoNumber(String soNumber);
    Page<SalesOrder> findByStatus(SalesOrderStatus status, Pageable pageable);
}
