package com.international_trade_logistics.trade_link_service.product.service;

import com.international_trade_logistics.trade_link_service.product.dto.ProductRequest;
import com.international_trade_logistics.trade_link_service.product.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductService
{
    ProductResponse createProduct(ProductRequest request);

    ProductResponse getProduct(Long id);

    List<ProductResponse> getAllProducts();

    ProductResponse updateProduct(Long id, ProductRequest request);

    String deleteProduct(Long id);

    Page<ProductResponse> getProducts(int page, int size);

    Page<ProductResponse> searchProducts(String keyword,int page,int size);

    Page<ProductResponse> searchByCategoryId(Long id,int page, int size);

    void uploadImage(String productCode, MultipartFile file);
}
