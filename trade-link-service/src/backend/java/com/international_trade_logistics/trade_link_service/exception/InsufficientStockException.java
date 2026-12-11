package com.international_trade_logistics.trade_link_service.exception;

public class InsufficientStockException extends RuntimeException
{
    public InsufficientStockException(String msg)
    {
        super(msg);
    }
}