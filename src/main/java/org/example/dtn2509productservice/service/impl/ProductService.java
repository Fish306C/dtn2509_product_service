package org.example.dtn2509productservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dtn2509productservice.dto.request.CreateProductRequest;
import org.example.dtn2509productservice.dto.request.LockProductItemRequest;
import org.example.dtn2509productservice.dto.request.LockProductRequest;
import org.example.dtn2509productservice.dto.request.ProductFilter;
import org.example.dtn2509productservice.dto.response.ProductResponse;
import org.example.dtn2509productservice.entity.ProductEntity;
import org.example.dtn2509productservice.exception.ApplicationException;
import org.example.dtn2509productservice.mapper.ProductMapper;
import org.example.dtn2509productservice.repository.CategoryRepository;
import org.example.dtn2509productservice.repository.ProductRepository;
import org.example.dtn2509productservice.service.IProducService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService implements IProducService
{
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Override
    @Transactional
    public ProductResponse create(CreateProductRequest createProductRequest) {
        var existedCategoryOptional = categoryRepository.findById(createProductRequest.getCategoryId());

        if (existedCategoryOptional.isEmpty())
        {
            throw new ApplicationException(404001, 404, "Category not found!");
        }

        ProductEntity productEntity = productMapper.toEnt(createProductRequest);
        productEntity.setCategoryid(existedCategoryOptional.get());
        productEntity.setIsDeleted(false);
        ProductEntity createdProductEntity = productRepository.save(productEntity);

        return productMapper.toRes(createdProductEntity);

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAll() {
        return productRepository.findByIsDeletedFalseOrIsDeletedIsNull()
                .stream()
                .map(productMapper::toRes)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> search(ProductFilter productFilter)
    {
        if (productFilter.getIds() == null || productFilter.getIds().isEmpty())
        {
            return Collections.emptyList();
        }

        return productRepository.findByIdIn(productFilter.getIds())
                .stream()
                .map(productMapper::toRes)
                .toList();
    }

//    @Override
//    @Transactional
//    public List<ProductResponse> lockProducts(LockProductRequest lockProductRequest) {
//        Map<String, Integer> productQuantityMap = buildProductQuantityMap(lockProductRequest);
//        List<ProductEntity> products = productRepository.findByIdInForUpdate(productQuantityMap.keySet().stream().toList());
//
//        Map<String, ProductEntity> productMap = products.stream()
//                .collect(Collectors.toMap(ProductEntity::getId, Function.identity()));
//
//        for (Map.Entry<String, Integer> entry : productQuantityMap.entrySet())
//        {
//            ProductEntity product = productMap.get(entry.getKey());
//            if (product == null)
//            {
//                throw new ApplicationException(404001, HttpStatus.NOT_FOUND.value(), "Product not found: " + entry.getKey());
//            }
//
//            Integer currentStock = product.getStock();
//            Integer quantity = entry.getValue();
//            if (currentStock == null)
//            {
//                throw new ApplicationException(400001, HttpStatus.BAD_REQUEST.value(), "Product stock is invalid: " + entry.getKey());
//            }
//
//            if (currentStock < quantity)
//            {
//                throw new ApplicationException(400002, HttpStatus.BAD_REQUEST.value(), "Product stock is not enough: " + entry.getKey());
//            }
//
//            product.setStock(currentStock - quantity);
//        }
//
//        return productRepository.saveAll(products)
//                .stream()
//                .map(productMapper::toRes)
//                .toList();
//    }


    @Override
    @Transactional
    public Boolean lockProducts(LockProductRequest lockProductRequest)
    {
        Map<String, Integer> productIdQuantityMap = buildProductQuantityMap(lockProductRequest);
        List<ProductEntity> products = productRepository.findByIdInForUpdate(productIdQuantityMap.keySet().stream().toList());

        // Validate thêm

        // Kiểm tra trong stock có còn hàng không
        for (ProductEntity productEntity: products)
        {
            Integer newStock = productEntity.getStock() - productIdQuantityMap.get(productEntity.getId()); //quantity của sản phẩm
            if (newStock < 0)
            {
                throw new ApplicationException(400001, HttpStatus.BAD_REQUEST.value(), "Stock is too low!");
            }
            productEntity.setStock(newStock);
        }

        productRepository.saveAll(products);
        return true;
    }

    private Map<String, Integer> buildProductQuantityMap(LockProductRequest lockProductRequest)
    {
        if (lockProductRequest == null || lockProductRequest.getItems() == null || lockProductRequest.getItems().isEmpty())
        {
            throw new ApplicationException(400000, HttpStatus.BAD_REQUEST.value(), "Product items are required!");
        }

        Map<String, Integer> productQuantityMap = new HashMap<>();
        for (LockProductItemRequest item : lockProductRequest.getItems())
        {
            if (item.getProductId() == null || item.getProductId().isBlank())
            {
                throw new ApplicationException(400000, HttpStatus.BAD_REQUEST.value(), "Product id is required!");
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0)
            {
                throw new ApplicationException(400000, HttpStatus.BAD_REQUEST.value(), "Product quantity must be positive!");
            }

            productQuantityMap.merge(item.getProductId(), item.getQuantity(), Integer::sum);
        }

        return productQuantityMap;
    }
}
