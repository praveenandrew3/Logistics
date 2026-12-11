package com.international_trade_logistics.trade_link_service.product.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "product")
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String productCode;

    private String productName;

    private String description;

    private BigDecimal unitPrice;

    private String unitOfMeasure;

    private Boolean active;

    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    @Column(name = "image_name")
    private String imageName;

    // MANY PRODUCTS BELONG TO ONE PRODUCT CATEGORY. THE FOREIGN KEY COLUMN IN MY TABLE IS CALLED category_id. and
    //  don't bring category now, bring it LAZILY later.
    @ManyToOne(fetch = FetchType.LAZY)   // many products one category  & fetch = "don't bring category now, when i ask"
    @JoinColumn(name = "category_id")   // this is table name in mysql
    private ProductCategory category;   // Product has a ProductCategory object, check ProductCategory class! which field has @ID and found it ! id fields has @Id! so id is primary key , now take category.getId() and put it category_id column in MYSQL
    // it holds one ProductCategory object
}
