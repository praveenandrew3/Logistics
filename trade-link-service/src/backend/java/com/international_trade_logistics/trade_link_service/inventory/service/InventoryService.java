package com.international_trade_logistics.trade_link_service.inventory.service;

import com.international_trade_logistics.trade_link_service.inventory.dto.GoodsReceiptRequest;
import com.international_trade_logistics.trade_link_service.inventory.dto.GoodsReceiptProductResponse;
import com.international_trade_logistics.trade_link_service.inventory.dto.InventoryResponse;

import java.util.List;

public interface InventoryService {


      GoodsReceiptProductResponse receiveGoods(GoodsReceiptRequest request);

      GoodsReceiptProductResponse getReceipt(Long receiptId);

      List<GoodsReceiptProductResponse> getReceipts();

      InventoryResponse getInventory(Long id);

      List<InventoryResponse> getAllInventories();
}