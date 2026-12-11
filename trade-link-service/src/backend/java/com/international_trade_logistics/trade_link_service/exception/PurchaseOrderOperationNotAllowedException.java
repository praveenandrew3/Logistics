package com.international_trade_logistics.trade_link_service.exception;

public class PurchaseOrderOperationNotAllowedException extends RuntimeException
{
    public PurchaseOrderOperationNotAllowedException(String msg)
    {
        super(msg);
    }
}
