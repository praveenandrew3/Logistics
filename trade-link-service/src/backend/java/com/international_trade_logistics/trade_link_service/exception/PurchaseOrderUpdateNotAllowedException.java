package com.international_trade_logistics.trade_link_service.exception;

public class PurchaseOrderUpdateNotAllowedException extends RuntimeException
{
    public PurchaseOrderUpdateNotAllowedException(String message)
    {
        super(message);
    }
}