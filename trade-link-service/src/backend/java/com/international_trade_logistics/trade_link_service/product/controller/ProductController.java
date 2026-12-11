package com.international_trade_logistics.trade_link_service.product.controller;

import com.international_trade_logistics.trade_link_service.product.dto.ProductRequest;
import com.international_trade_logistics.trade_link_service.product.dto.ProductResponse;
import com.international_trade_logistics.trade_link_service.product.service.ProductServiceImplement;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
@Tag(name = "Product API", description = "All API's for Product - Create, Get, Update, Delete")
public class ProductController
{
    private final ProductServiceImplement productService;

    @PostMapping
    @Operation(summary = "Create New Product")

    @ApiResponses({
            @ApiResponse(responseCode = "400", description = "Invalid Input"),
            @ApiResponse(responseCode = "201",description = "Prodcut Created Successfully!")
    })
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest)
    {
        return ResponseEntity.ok(productService.createProduct(productRequest));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Product By ID")
    public ResponseEntity<ProductResponse> getProduct(@Parameter(description = "Enter Product ID")
                                                      @PathVariable("id") Long id)
    {
        return ResponseEntity.ok(productService.getProduct(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@RequestBody ProductRequest productRequest,
                                                         @PathVariable("id") Long id)
    {
        return ResponseEntity.ok(productService.updateProduct(id,productRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable("id") Long id)
    {
        String msg =  productService.deleteProduct(id);
        return ResponseEntity.ok(msg);
    }

    // PAGINATION 0 TO 9 PAGES WITH 10 PRODUCTS EACH PAGE

    @GetMapping
    @Operation(summary = "Get All Products ",
            description = "This API Will Return Page by Page (10 Products in Single Page) from DataBase")
    public ResponseEntity<Page<ProductResponse>> getProducts(@RequestParam(name = "page", defaultValue = "0") int page,
                                                             @RequestParam(name = "size", defaultValue = "10") int size)
    {
        return ResponseEntity.ok(productService.getProducts(page,size));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<ProductResponse>> searchProduct(@RequestParam(name="keyword") String keyword,
                                                               @RequestParam(name = "page", defaultValue = "0") int page,
                                                               @RequestParam(name = "size", defaultValue = "10") int size)
    {
        return ResponseEntity.ok(productService.searchProducts(keyword,page,size));
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<Page<ProductResponse>> searchByCategoryId(@PathVariable("categoryId") Long id,
                                                                    @RequestParam(name="page", defaultValue="0") int page,
                                                                    @RequestParam(name="size",defaultValue = "5") int size)
    {
        return ResponseEntity.ok(productService.searchByCategoryId(id,page,size));
    }

    // upload the product image to the DB
    @PostMapping(value = "/{productCode}/image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadImage(@PathVariable("productCode") String productCode,
                                              @RequestParam("file") MultipartFile file)
    {
        productService.uploadImage(productCode,file);
        return ResponseEntity.ok("Image Uploaded Successfully");
    }


    // only get image url link for map purpose
    @GetMapping("/image/{fileName}")
    public ResponseEntity<Resource> getImage(@PathVariable("fileName") String fileName) throws IOException
    {
        Path path = Paths.get("X:\\Microservices\\logistics\\trade-link-service\\src\\main\\java\\com\\international_trade_logistics\\trade_link_service\\product\\product_image/")
                .resolve(fileName);
        Resource resource = new UrlResource(path.toUri());

        return ResponseEntity.ok().contentType(MediaType.IMAGE_PNG).body(resource);
    }
}