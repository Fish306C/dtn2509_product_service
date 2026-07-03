package org.example.dtn2509productservice.service;

import org.example.dtn2509productservice.dto.request.CreateProductRequest;
import org.example.dtn2509productservice.dto.request.LockProductRequest;
import org.example.dtn2509productservice.dto.request.ProductFilter;
import org.example.dtn2509productservice.dto.response.ProductResponse;

import java.util.List;

public interface IProducService
{
    ProductResponse create(CreateProductRequest createProductRequest);

    List<ProductResponse> getAll();

    List<ProductResponse> search(ProductFilter productFilter);

    Boolean lockProducts(LockProductRequest lockProductRequest);
}
