package com.international_trade_logistics.trade_link_service.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T>
{
    Boolean status;

    private String message;

    private T data;

    private LocalDateTime timestamp;
}
