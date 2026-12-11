package com.international_trade_logistics.trade_link_service.exception;

public class CustomerAlreadyExistsException extends RuntimeException
{
    public CustomerAlreadyExistsException(String message)
    {
        super(message);
    }
}
