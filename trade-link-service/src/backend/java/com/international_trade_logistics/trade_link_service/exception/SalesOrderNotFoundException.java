package com.international_trade_logistics.trade_link_service.exception;

public class SalesOrderNotFoundException extends RuntimeException
{
    public SalesOrderNotFoundException(String msg)
    {
        super(msg);
    }
}
