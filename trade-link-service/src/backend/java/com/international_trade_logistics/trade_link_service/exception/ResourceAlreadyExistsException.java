package com.international_trade_logistics.trade_link_service.exception;

public class ResourceAlreadyExistsException extends RuntimeException
{
    public ResourceAlreadyExistsException(String message)
    {
        super(message);
    }
}