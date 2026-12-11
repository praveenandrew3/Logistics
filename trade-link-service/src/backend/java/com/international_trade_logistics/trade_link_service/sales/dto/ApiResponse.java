package com.international_trade_logistics.trade_link_service.sales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class ApiResponse<T>
{
    private Boolean status;

    private String message;

    private T data;

    private LocalDateTime timestamp;
}
