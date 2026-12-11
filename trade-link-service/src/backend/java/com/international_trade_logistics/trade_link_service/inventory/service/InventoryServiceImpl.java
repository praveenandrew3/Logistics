package com.international_trade_logistics.trade_link_service.inventory.service;

import com.international_trade_logistics.trade_link_service.exception.*;
import com.international_trade_logistics.trade_link_service.inventory.dto.GoodsReceiptRequest;
import com.international_trade_logistics.trade_link_service.inventory.dto.GoodsReceiptProductResponse;
import com.international_trade_logistics.trade_link_service.inventory.dto.InventoryResponse;
import com.international_trade_logistics.trade_link_service.inventory.entity.GoodProductReceipt;
import com.international_trade_logistics.trade_link_service.inventory.entity.Inventory;
import com.international_trade_logistics.trade_link_service.inventory.repository.GoodProductReceiptRepo;
import com.international_trade_logistics.trade_link_service.inventory.repository.InventoryRepository;
import com.international_trade_logistics.trade_link_service.purchase.entity.PurchaseOrder;
import com.international_trade_logistics.trade_link_service.purchase.enum_status.PurchaseOrderStatus;
import com.international_trade_logistics.trade_link_service.purchase.repository.PurchaseOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements  InventoryService
{

    private final InventoryRepository inventoryRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final GoodProductReceiptRepo goodProductReceiptRepo;


    @Override
    public GoodsReceiptProductResponse receiveGoods(GoodsReceiptRequest request)
    {
        // Receive Inventory
        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(request.getPurchaseOrderId())
                        .orElseThrow(() -> new PurchaseOrderNotFoundException("Purchase Order Not Found"));

        // Validate Status
        if (purchaseOrder.getStatus() != PurchaseOrderStatus.APPROVED)
        {
            throw new PurchaseOrderOperationNotAllowedException("Only Approved Purchase Orders Can Be Received");
        }



        System.out.println("Received Quantity : " + request.getReceivedQuantity());
        System.out.println("Purchase Quantity "  + purchaseOrder.getQuantity());
        // Validate Quantity
        if(!request.getReceivedQuantity().equals(purchaseOrder.getQuantity()))
        {
            throw new InventoryReceivedDifferentArugumentValue("Received + Damaged + Missing must equal Ordered Quantity");
        }



        GoodProductReceipt goodProductReceipt = GoodProductReceipt.builder()
                .receiptNumber(generateReceiptNumber())
                .purchaseOrderId(purchaseOrder.getId())
                .supplier(purchaseOrder.getSupplier())
                .product(purchaseOrder.getProduct())
                .orderedQuantity(purchaseOrder.getQuantity())
                .receivedQuantity(request.getReceivedQuantity())
                .damagedQuantity(request.getDamagedQuantity())
                .missingQuantity(request.getMissingQuantity())
                .warehouseAddress(request.getWarehouseAddress())
                .warehouseName(request.getWarehouseName())
                .currentGoodProduct(request.getReceivedQuantity() - (request.getDamagedQuantity() + request.getMissingQuantity()))
                .lastUpdated(LocalDateTime.now())
                .build();


                goodProductReceipt.setRemarks("Today Arrived Good Products From " + purchaseOrder.getSupplier().getSupplierName()
                + " To our Location " + "of the Products : " + purchaseOrder.getProduct().getProductName()
                + " Received Quantity : " + request.getReceivedQuantity() + " Damaged Quantity : " + request.getDamagedQuantity()
                + " Missing Quantity : " + request.getMissingQuantity() + " Total Avaiable Quantity : " +
                (goodProductReceipt.getReceivedQuantity() - (request.getMissingQuantity() + request.getMissingQuantity())));

               goodProductReceipt =  goodProductReceiptRepo.save(goodProductReceipt);

        Inventory inventory = inventoryRepository.findByProduct_Id(purchaseOrder.getProduct().getId())
                                                  .orElse(null);

        if(inventory == null)
        {
            inventory = Inventory.builder()
                            .product(purchaseOrder.getProduct())
                            .availableQuantity(request.getReceivedQuantity())
                            .lastUpdated(LocalDateTime.now())
                            .build();
        }
        else
        {
            inventory.setAvailableQuantity(inventory.getAvailableQuantity() + request.getReceivedQuantity());
            inventory.setLastUpdated(LocalDateTime.now());
        }

        inventory = inventoryRepository.save(inventory);

        purchaseOrder.setStatus(PurchaseOrderStatus.RECEIVED);
        purchaseOrderRepository.save(purchaseOrder);

        return map(goodProductReceipt);
    }

    @Override
    public GoodsReceiptProductResponse getReceipt(Long receiptId)
    {
        GoodProductReceipt goodProductReceipt = goodProductReceiptRepo.findById(receiptId)
                .orElseThrow(()-> new GoodsProductReceiptNotFoundException("Goods Product Receipts Not Found ! Please Check ID"));

        return map(goodProductReceipt);
    }

    @Override
    public List<GoodsReceiptProductResponse> getReceipts()
    {
          return goodProductReceiptRepo.findAll()
                  .stream().map(this::map).toList();
    }

    @Override
    public InventoryResponse getInventory(Long id)
    {
         Optional<Inventory> res = inventoryRepository.findById(id);
         if (res.isPresent())
         {
             Inventory inventory = res.get();
             return InventoryResponse.builder()
                     .id(inventory.getId())
                     .availableQuantity(inventory.getAvailableQuantity())
                     .productName(inventory.getProduct().getProductName())
                     .description(inventory.getProduct().getDescription())
                     .lastUpdated(inventory.getLastUpdated())
                     .build();
         }
         throw  new InventoryNotFoundException("Inventory ID Not Found !");
    }

    @Override
    public List<InventoryResponse> getAllInventories()
    {
        return inventoryRepository.findAll().stream().map(this::convertToDTO).toList();
    }

   private InventoryResponse convertToDTO(Inventory inventory)
   {
       return InventoryResponse.builder()
               .id(inventory.getId())
               .availableQuantity(inventory.getAvailableQuantity())
               .productName(inventory.getProduct().getProductName())
               .description(inventory.getProduct().getDescription())
               .lastUpdated(inventory.getLastUpdated())
               .build();
   }


    private GoodsReceiptProductResponse map(GoodProductReceipt obj)
    {
        return GoodsReceiptProductResponse.builder()
                .goodsProductId(obj.getId())
                .supplerId(obj.getSupplier().getId())
                .productId(obj.getProduct().getId())
                .productCode(obj.getProduct().getProductCode())
                .productName(obj.getProduct().getProductName())
                .availableQuantity(obj.getCurrentGoodProduct())
                .unitPrice(obj.getProduct().getUnitPrice())
                .remarks(obj.getRemarks())
                .wareHouseName(obj.getWarehouseName())
                .wareHouseLocation(obj.getWarehouseAddress())
                .lastUpdated(obj.getLastUpdated())
                .build();
    }


    private String generateReceiptNumber()
    {
        // example : LOGIS-A7B9X2K1
        String random = UUID.randomUUID().toString().replace("-", "").substring(0,8).toUpperCase();
        return "LOGIS-" + random;
    }
}
