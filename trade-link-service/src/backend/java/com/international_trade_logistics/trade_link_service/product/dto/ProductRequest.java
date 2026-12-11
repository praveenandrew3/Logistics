package com.international_trade_logistics.trade_link_service.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductRequest
{

    @NotBlank(message = "Product Code can't be empty")
    @Schema(description = "Product Code", example = "ELE001,BIB001")
    private String productCode;

    @NotBlank(message = "Product Name can't be empty")  // only string
    @Schema(description = "Product Name Can't be empty!", example = "Welding Machine,Dell Latitude Laptop")
    private String productName;

    @NotNull(message = "description can't be give NULL")
    @Schema(description = "Please give small description of the product!", example = "Laptop -> Electronics things ")
    private String description;

    @NotNull(message = "Category ID is required")  // long , integer, numberice number
    @Min(value = 1, message = "Category ID must be 1 or more")
    @Max(value = 6, message = "Category Id must be 5 or less")
    @Schema(description = "Only Give 1,2,3,4,5,6 Category", example = "1-Electronics,2-Food,3-Textiles,4-Automobile,5-Machinery")
    private Long categoryId;

    private BigDecimal unitPrice;

    private String unitOfMeasure;
}
