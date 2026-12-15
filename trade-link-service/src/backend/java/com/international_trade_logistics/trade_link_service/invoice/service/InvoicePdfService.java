
package com.international_trade_logistics.trade_link_service.invoice.service;

import com.international_trade_logistics.trade_link_service.invoice.entity.Invoice;
import com.international_trade_logistics.trade_link_service.invoice.entity.InvoiceItem;
import com.international_trade_logistics.trade_link_service.invoice.repository.InvoiceRepository;
import com.international_trade_logistics.trade_link_service.product.entity.Product;
import com.international_trade_logistics.trade_link_service.sales.entity.SalesOrder;
import lombok.RequiredArgsConstructor;
import org.openpdf.text.pdf.PdfPCell;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class InvoicePdfService
{
    private final InvoiceRepository invoiceRepository;
    @Value("${invoice.pdf.folder:invoices/}")
    private String pdfFolder;

    public byte[] generateInvoicePdf(Invoice invoice) throws Exception
    {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, output);
        document.open();

        //TITLE
        Font titleFont = new Font(Font.HELVETICA, 25, Font.BOLD);
        Paragraph title = new Paragraph("INTERNATIONAL EXPORT & IMPORT INVOICE", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        // format date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyy hh:mm a");
        String formattedDate = invoice.getInvoiceDate() != null ? invoice.getInvoiceDate().format(formatter) : "";

        Font subFont = new Font(Font.HELVETICA, 14, Font.COURIER);
        Font statusFont = new Font(Font.HELVETICA, 14, Font.BOLD);
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Invoice No: " + invoice.getInvoiceNumber(),subFont));
        document.add(new Paragraph("Invoice Date: " + formattedDate,subFont));
        document.add(new Paragraph("Customer: " + invoice.getCustomer().getCustomerName().toUpperCase(),subFont));
        document.add(new Paragraph("Company Name : " + invoice.getCustomer().getCompanyName().toUpperCase(),subFont));
        document.add(new Paragraph("Customer Email : " + invoice.getCustomer().getEmail(),subFont));
        document.add(new Paragraph("Customer Phone Number : " + invoice.getCustomer().getPhoneNumber(),subFont));
        document.add(new Paragraph("Customer Address  : " + invoice.getCustomer().getAddress().toUpperCase(),subFont));
        document.add(new Paragraph("SalesOrder Id  : " + invoice.getSalesOrder().getId(),subFont));
        document.add(new Paragraph("Status : " + invoice.getStatus(),statusFont));
        document.add(new Paragraph(" "));
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{3,1,2,2});

        Font headerFont = new Font(Font.HELVETICA, 12, Font.BOLD);
        table.addCell(new PdfPCell(new Phrase("Product",headerFont)));
        table.addCell(new PdfPCell(new Phrase("Quantity",headerFont)));
        table.addCell(new PdfPCell(new Phrase("Unit Price (rupees)",headerFont)));
        table.addCell(new PdfPCell(new Phrase("Total (rupees)",headerFont)));

        //  THIS LOOP PRINTS ALL PRODUCTS - 1 Row Per Product!
        for (InvoiceItem item : invoice.getItems())
        {
            table.addCell(item.getProduct().getProductName());
            table.addCell(String.valueOf(item.getQuantity()));
            table.addCell(item.getUnitPrice().toString());
            table.addCell(item.getLineTotal().toString());
        }

        document.add(table);

        document.add(new Paragraph(" "));
        document.add(new Paragraph("Grand Total: ₹ "+invoice.getTotalAmount().toString(),subFont));

        document.close();

        return output.toByteArray();
    }

    // 2. AUTO SAVE PDF IN FOLDER - For Laptop Reference
    public void savePdfToFolder(Invoice invoice) throws Exception
    {
        byte[] pdfBytes = generateInvoicePdf(invoice);

        Path folder = Paths.get(pdfFolder);
        if (!Files.exists(folder))
        {
            Files.createDirectories(folder);
        }

        String folderPath = pdfFolder;
        if (!folderPath.endsWith("/") && !folderPath.endsWith("\\"))
        {
            folderPath = folderPath + "/";
        }

        String filePath = folderPath + invoice.getSalesOrder().getCustomer().getPhoneNumber()+"_"+invoice.getSalesOrder().getCustomer().getCompanyName() + ".pdf";
        File file = new File(filePath);
        String savePdfNameInDB = file.getName();
        Files.write(Paths.get(filePath), pdfBytes);
        invoice.setInvoicePDF(savePdfNameInDB);
        invoiceRepository.save(invoice);

        System.out.println("PDF Saved At: " + filePath);

    }
}