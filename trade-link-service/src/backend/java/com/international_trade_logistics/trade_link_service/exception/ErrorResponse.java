package com.international_trade_logistics.trade_link_service.exception;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ErrorResponse
{
    private LocalDateTime timestamp;

    private Integer status;

    private String error;

    private String message;

    private Map<String,String> errors;

    private String path;
}
