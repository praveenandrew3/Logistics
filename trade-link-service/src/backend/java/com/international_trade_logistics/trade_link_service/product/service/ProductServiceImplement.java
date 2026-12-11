package com.international_trade_logistics.trade_link_service.product.service;

import com.international_trade_logistics.trade_link_service.product.dto.ProductRequest;
import com.international_trade_logistics.trade_link_service.product.dto.ProductResponse;
import com.international_trade_logistics.trade_link_service.product.entity.Product;
import com.international_trade_logistics.trade_link_service.product.entity.ProductCategory;
import com.international_trade_logistics.trade_link_service.exception.ProductNotFoundException;
import com.international_trade_logistics.trade_link_service.exception.ResourceAlreadyExistsException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.international_trade_logistics.trade_link_service.product.repository.ProductCategoryRepository;
import com.international_trade_logistics.trade_link_service.product.repository.ProductRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class ProductServiceImplement implements ProductService
{
    private final ProductRepository productRepository;
    private final ProductCategoryRepository productCategoryRepository;

    public ProductServiceImplement(ProductRepository productRepository, ProductCategoryRepository productCategoryRepository)
    {
        this.productRepository = productRepository;
        this.productCategoryRepository = productCategoryRepository;
    }

    @Override
    public ProductResponse createProduct(ProductRequest request)
    {
        if (productRepository.existsByProductCode(request.getProductCode()))
        {
            throw new ResourceAlreadyExistsException("Product already exists");
        }

        ProductCategory category = productCategoryRepository.findById(request.getCategoryId())
                .orElseThrow();

        Product product = Product.builder()
                .productCode(request.getProductCode())
                .productName(request.getProductName())
                .description(request.getDescription())
                .unitPrice(request.getUnitPrice())
                .unitOfMeasure(request.getUnitOfMeasure())
                .active(true)
                .createdDate(LocalDateTime.now())
                .category(category)
                .build();

        product  = productRepository.save(product);

        return map(product);
    }

    @Override
    public ProductResponse getProduct(Long id)
    {
        Product product = productRepository.findById(id)
                .orElseThrow(
                        ()-> new ProductNotFoundException("Product Not Found with id : " + id));

        return map(product);
    }

    @Override
    public List<ProductResponse> getAllProducts()
    {
        List<Product> list =  productRepository
                .findAll();

        return list.stream().map(this::map).toList();
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest request)
    {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new ProductNotFoundException("Product Not Found ! Please Check the Product ID"));

        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setUnitPrice(request.getUnitPrice());
        product.setUnitOfMeasure(request.getUnitOfMeasure());
        product.setUpdatedDate(LocalDateTime.now());

        return map(productRepository.save(product));
    }

    @Override
    public String deleteProduct(Long id)
    {
        boolean check = productRepository.existsById(id);
        if (check) {
            productRepository.deleteById(id);
            return "Product Deleted Successfully";
        }
        return "Please Check the Product ID";
    }

    @Override
    public Page<ProductResponse> getProducts(int page, int size)
    {
        Pageable pageable = PageRequest.of(page,size);

        return  productRepository.findAll(pageable)
                .map(this::map);
    }
    @Override
    public Page<ProductResponse>  searchProducts(String keyword, int page, int size)
    {
        Pageable pageable = PageRequest.of(page,size);
        Page<ProductResponse> result = productRepository.findByProductCodeContainingIgnoreCaseOrProductNameContainingIgnoreCase(
                        keyword,keyword,pageable)
                .map(this::map);
        return result;
    }

    @Override
    public Page<ProductResponse> searchByCategoryId(Long id,int page, int size)
    {
        Pageable pages = PageRequest.of(page,size);
        return productRepository.findByCategoryId(id,pages)
                .map(this::map);
    }

    // image upload
    @Override
    public void uploadImage(String productCode, MultipartFile file)
    {
        Optional<Product> result = productRepository.findByProductCode(productCode);

        if(result.isEmpty())
        {
            throw new ProductNotFoundException("Product Not Found! Please Check Your Product Code");
        }

        Product product = result.get();
        String fileName = System.currentTimeMillis()+ "_" + file.getOriginalFilename();

        // where to Save (make full address)  - in server folder. Path = "Address of file in computer"
        Path targetLocation = Paths.get("X:\\Microservices\\logistics\\trade-link-service\\src\\main\\java\\com\\international_trade_logistics\\trade_link_service\\product\\product_image/"+ fileName);
        // this is a moment Physical image is created in server !

        try
        {
            Files.copy(file.getInputStream(),targetLocation, StandardCopyOption.REPLACE_EXISTING);
        }
        // if Folder not found ? disk full ? permission issue ? then throw msg.
        catch (IOException e)
        {
            throw new RuntimeException("Unable to Save Image ");
        }
        product.setImageName(fileName);
        productRepository.save(product);
    }

    private ProductResponse map(Product product)
    {
        String imageUrl = null;
        if (product.getImageName() != null)
        {
            imageUrl = "http://localhost:8081/api/v1/products/image/" + product.getImageName();
        }
        return ProductResponse.builder()
                .productName(product.getProductName())
                .categoryName(product.getCategory().getCategoryName())
                .description(product.getDescription())
                .unitPrice(product.getUnitPrice())
                .active(product.getActive())
                .productCode(product.getProductCode())
                .imageUrl(imageUrl)
                .build();
    }
}