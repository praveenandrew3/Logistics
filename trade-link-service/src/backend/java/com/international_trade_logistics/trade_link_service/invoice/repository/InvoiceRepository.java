package com.international_trade_logistics.trade_link_service.invoice.repository;

import com.international_trade_logistics.trade_link_service.invoice.entity.Invoice;
import com.international_trade_logistics.trade_link_service.invoice.enum_status.InvoiceStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long>
{

    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);

    Page<Invoice> findByStatus(InvoiceStatus keyword, Pageable pageable);

    boolean existsBySalesOrder_Id(Long salesOrderId);
}