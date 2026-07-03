package org.example.dtn2509productservice.service;

import org.example.dtn2509productservice.dto.request.CreateCategoryRequest;
import org.example.dtn2509productservice.dto.response.CategoryResponse;

import java.util.List;

public interface ICategoryService
{
    CategoryResponse create(CreateCategoryRequest createCategoryRequest);

    List<CategoryResponse> getAll();
}
