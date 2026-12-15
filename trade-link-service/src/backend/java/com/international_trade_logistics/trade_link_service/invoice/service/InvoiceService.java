package com.international_trade_logistics.trade_link_service.invoice.service;

import com.international_trade_logistics.trade_link_service.invoice.dto.InvoiceRequest;
import com.international_trade_logistics.trade_link_service.invoice.dto.InvoiceResponse;
import com.international_trade_logistics.trade_link_service.invoice.entity.Invoice;
import com.international_trade_logistics.trade_link_service.invoice.enum_status.InvoiceStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface InvoiceService
{

    InvoiceResponse createInvoice(InvoiceRequest request);

    InvoiceResponse getInvoice(Long id);

    List<InvoiceResponse> getInvoices(int page, int size);

    String deleteInvoice(Long id);

    List<InvoiceResponse> searchInvoice(InvoiceStatus key, Pageable pageable);

}
