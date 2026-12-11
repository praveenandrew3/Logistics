package com.international_trade_logistics.trade_link_service.service;

import com.international_trade_logistics.trade_link_service.product.dto.ProductResponse;
import com.international_trade_logistics.trade_link_service.product.service.ProductServiceImplement;
import com.international_trade_logistics.trade_link_service.product.entity.Product;
import com.international_trade_logistics.trade_link_service.product.entity.ProductCategory;
import com.international_trade_logistics.trade_link_service.supplier.dto.SupplierResponse;
import com.international_trade_logistics.trade_link_service.supplier.entity.Supplier;
import com.international_trade_logistics.trade_link_service.supplier.repository.SupplierRepository;
import com.international_trade_logistics.trade_link_service.supplier.service.SupplierServiceImplementation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.international_trade_logistics.trade_link_service.product.repository.ProductRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // ✅ Tells JUnit to use Mockito! PLEASE GIVE THE MOCKITO FOR THIS CLASS
public class ProductServiceTest
{
    @Mock
    private ProductRepository repoProduct; // ✅ Fake DB

    @InjectMocks
    private ProductServiceImplement service; // ✅ Real Service + Fake DB

    // Test case 1 : product exists

    @Test
    void testGetProductById_ShouldReturnProduct()
    {
        ProductCategory category = ProductCategory.builder()
                .id(6L)
                .categoryCode("BIB")
                .categoryName("Book")
                .description("Printed Book with Paper and Knowledge")
                .build();
        // 1. ARRANGE - Teach Fake DB and only in RAM not in MYSQL
        Product fakeProduct = Product.builder()
                .id(1L)
                .productCode("BIB003")
                .productName("Bible")
                .description("The Bible is a Holy One !")
                .unitPrice(new BigDecimal("1000.00"))
                .unitOfMeasure("PCS")
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now().plusDays(15))
                .active(true)
                .category(category)
                .build();

        when(repoProduct.findById(1L)).thenReturn(Optional.of(fakeProduct));

        // 2. ACT - Call Real Service
        ProductResponse result = service.getProduct(1L);

        // 3. ASSERT - Check with JUnit
        assertNotNull(result);
        assertEquals("BIB003", result.getProductCode());
        verify(repoProduct, times(1)).findById(1L); // Mockito check - "Was DB called 1 time?"
    }

    @Test
    void testGetProductById_ShouldThrowException_WhenNotFount()
    {
        when(repoProduct.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, ()->{
            service.getProduct(99L);
        });
    }

    @Test
    void testGetAllProducts_ShouldReturnAllProducts()
    {
        // 1. ARRANGE - MAKE Category
        ProductCategory category = ProductCategory.builder()
                .id(6L)
                .categoryCode("BIB")
                .categoryName("Book")
                .description("Printed Book with Paper and Knowledge")
                .build();

        // 1. ARRANGE - MAKE FAKE PRODUCT 1 - BIBLE
        Product fakeProduct1 = Product.builder()
                .id(1L)
                .productCode("BIB001")
                .productName("Old Testaments")
                .description("The Bible is a Holy One !")
                .unitPrice(new BigDecimal("500.00"))
                .unitOfMeasure("PCS")
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now().plusDays(15))
                .active(true)
                .category(category)
                .build();

        // 1. ARRANGE - MAKE FAKE PRODUCT 1 - BIBLE
        Product fakeProduct2 = Product.builder()
                .id(1L)
                .productCode("BIB004")
                .productName("New Testaments")
                .description("The Bible is a Holy One !")
                .unitPrice(new BigDecimal("500.00"))
                .unitOfMeasure("PCS")
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now().plusDays(15))
                .active(true)
                .category(category)
                .build();

        // 1. ARRANGE - FAKE DB
        when(repoProduct.findAll()).thenReturn(List.of(fakeProduct1,fakeProduct2));

        // 2. Act real service
        List<ProductResponse> result = service.getAllProducts();

        // 3. ASSERT - CHECKING THE OUTPUT
        assertNotNull(result);
        assertEquals(2,result.size());
        assertEquals("Old Testaments",result.get(0).getProductName());
        assertEquals("New Testaments",result.get(1).getProductName());
        verify(repoProduct,times(1)).findAll();
    }
}