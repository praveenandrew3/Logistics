package com.international_trade_logistics.trade_link_service.invoice.service;

import com.international_trade_logistics.trade_link_service.exception.InvoiceAlreadyExistsException;
import com.international_trade_logistics.trade_link_service.exception.InvoiceNotFoundException;
import com.international_trade_logistics.trade_link_service.exception.SalesOrderNotFoundException;
import com.international_trade_logistics.trade_link_service.invoice.dto.InvoiceItemResponse;
import com.international_trade_logistics.trade_link_service.invoice.dto.InvoiceRequest;
import com.international_trade_logistics.trade_link_service.invoice.dto.InvoiceResponse;
import com.international_trade_logistics.trade_link_service.invoice.entity.Invoice;
import com.international_trade_logistics.trade_link_service.invoice.entity.InvoiceItem;
import com.international_trade_logistics.trade_link_service.invoice.enum_status.InvoiceStatus;
import com.international_trade_logistics.trade_link_service.invoice.repository.InvoiceRepository;
import com.international_trade_logistics.trade_link_service.sales.entity.SalesOrder;
import com.international_trade_logistics.trade_link_service.sales.entity.SalesOrderItem;
import com.international_trade_logistics.trade_link_service.sales.repository.SalesOrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InvoiceServiceImpl implements InvoiceService
{
    private final InvoiceRepository invoiceRepository;
    private final SalesOrderRepository salesOrderRepository;
    private final InvoicePdfService invoicePdfService;

    @Override
    public InvoiceResponse createInvoice(InvoiceRequest request)
    {
        SalesOrder salesOrder = salesOrderRepository.findById(request.getSalesOrderId())
                .orElseThrow(() -> new SalesOrderNotFoundException("Sales Order Not Found"));

        // Prevent Duplicate Invoice
        if(invoiceRepository.existsBySalesOrder_Id(salesOrder.getId()))
        {
            throw new InvoiceAlreadyExistsException("Invoice Already Exists For This Sales Order");
        }

        String invoiceNumber = "INV" + System.currentTimeMillis();

        Invoice invoice = Invoice.builder()
                .invoiceNumber(invoiceNumber)
                .salesOrder(salesOrder)
                .customer(salesOrder.getCustomer())
                .totalAmount(salesOrder.getTotalAmount())
                .status(InvoiceStatus.UNPAID)
                .invoiceDate(LocalDateTime.now())
                .createdDate(LocalDateTime.now())
                .build();

        List<InvoiceItem> itemsResult = new ArrayList<>();

        for (SalesOrderItem items : salesOrder.getItems())
        {
             InvoiceItem invoiceItem = InvoiceItem.builder()
                     .invoice(invoice)
                     .product(items.getProduct())
                     .quantity(items.getQuantity())
                     .unitPrice(items.getUnitPrice())
                     .lineTotal(items.getLineTotal())
                     .build();

            itemsResult.add(invoiceItem);
        }

        invoice.setItems(itemsResult);
        invoice = invoiceRepository.save(invoice);

        try {
            invoicePdfService.savePdfToFolder(invoice);
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }

        return map(invoice);
    }


    @Override
    public InvoiceResponse getInvoice(Long id)
    {
        Invoice invoice = invoiceRepository.findById(id).orElseThrow(() -> new InvoiceNotFoundException("Invoice Not Found"));

        return map(invoice);
    }

    @Override
    public List<InvoiceResponse> getInvoices(int page, int size)
    {
        Pageable pageable = PageRequest.of(page, size);

        Page<Invoice> res = invoiceRepository.findAll(pageable);

        return res.stream().map(this::map).toList();
    }

    @Override
    public String deleteInvoice(Long id)
    {
        Invoice invoice = invoiceRepository.findById(id).orElseThrow(() -> new InvoiceNotFoundException("Invoice Not Found"));

        invoiceRepository.delete(invoice);

        return "Deleted Successfully";
    }

    @Override
    public List<InvoiceResponse> searchInvoice(InvoiceStatus key, Pageable pageable)
    {
        Page<Invoice> res = invoiceRepository.findByStatus(key,pageable);

        if (res.isEmpty())
        {
            throw new InvoiceNotFoundException("There is no invoice of this status!");
        }
        return res.stream().map(this::map).toList();
    }

    private InvoiceResponse map(Invoice invoice)
    {
        return InvoiceResponse.builder()
                .id(invoice.getId())
                .invoiceNumber(invoice.getInvoiceNumber())
                .salesOrderNumber(invoice.getSalesOrder().getSoNumber())
                .customerCode(invoice.getCustomer().getCustomerCode())
                .customerName(invoice.getCustomer().getCustomerName())
                .totalAmount(invoice.getTotalAmount())
                .status(invoice.getStatus())
                .invoiceDate(invoice.getInvoiceDate())
                .items(invoice.getItems().stream().map(this::mapItem).toList())
                .build();
    }

    private InvoiceItemResponse mapItem(InvoiceItem item)
    {
        return InvoiceItemResponse.builder()
                .productCode(item.getProduct().getProductCode())
                .productName(item.getProduct().getProductName())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .lineTotal(item.getLineTotal())
                .build();
    }
}