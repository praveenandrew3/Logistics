package com.international_trade_logistics.trade_link_service.exception;

public class PurchaseOrderNotFoundException
        extends RuntimeException {

    public PurchaseOrderNotFoundException(String message) {

        super(message);
    }
}