package com.international_trade_logistics.trade_link_service.exception;

public class SupplierAlreadyExistsException extends RuntimeException
{
    public SupplierAlreadyExistsException(String msg)
    {
        super(msg);
    }
}