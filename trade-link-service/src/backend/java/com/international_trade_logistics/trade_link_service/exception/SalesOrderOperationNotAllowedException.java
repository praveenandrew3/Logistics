package com.international_trade_logistics.trade_link_service.exception;

public class SalesOrderOperationNotAllowedException extends RuntimeException
{
    public SalesOrderOperationNotAllowedException(String msg)
    {
        super(msg);
    }
}
