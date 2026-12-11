package com.international_trade_logistics.trade_link_service.product.repository;

import com.international_trade_logistics.trade_link_service.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository
        extends JpaRepository<Product,Long>
{
    Optional<Product> findByProductCode(String productCode);

    boolean existsByProductCode(String productCode);

    Page<Product> findByProductCodeContainingIgnoreCaseOrProductNameContainingIgnoreCase(
            String productCode, String productName, Pageable pageable);

    Page<Product> findByCategoryId(Long id,Pageable pageable);


}