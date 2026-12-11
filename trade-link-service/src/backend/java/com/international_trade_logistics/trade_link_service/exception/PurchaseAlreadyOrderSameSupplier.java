package com.international_trade_logistics.trade_link_service.exception;

public class PurchaseAlreadyOrderSameSupplier extends RuntimeException
{
    public PurchaseAlreadyOrderSameSupplier(String msg)
    {
        super(msg);
    }
}
