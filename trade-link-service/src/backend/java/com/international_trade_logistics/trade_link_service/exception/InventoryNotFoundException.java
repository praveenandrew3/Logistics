package com.international_trade_logistics.trade_link_service.exception;

public class InventoryNotFoundException extends RuntimeException
{
    public InventoryNotFoundException(String msg)
    {
        super(msg);
    }
}