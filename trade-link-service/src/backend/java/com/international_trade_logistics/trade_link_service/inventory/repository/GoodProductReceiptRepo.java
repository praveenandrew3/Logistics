package com.international_trade_logistics.trade_link_service.inventory.repository;

import com.international_trade_logistics.trade_link_service.inventory.entity.GoodProductReceipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoodProductReceiptRepo extends JpaRepository<GoodProductReceipt,Long>
{

}
