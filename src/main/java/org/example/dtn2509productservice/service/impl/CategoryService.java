package org.example.dtn2509productservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dtn2509productservice.dto.request.CreateCategoryRequest;
import org.example.dtn2509productservice.dto.response.CategoryResponse;
import org.example.dtn2509productservice.entity.CategoryEntity;
import org.example.dtn2509productservice.exception.ApplicationException;
import org.example.dtn2509productservice.mapper.CategoryMapper;
import org.example.dtn2509productservice.repository.CategoryRepository;
import org.example.dtn2509productservice.service.ICategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService
{
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse create(CreateCategoryRequest createCategoryRequest) {
        String parentId = createCategoryRequest.getParentId();
        if (parentId != null && !parentId.isBlank() && categoryRepository.findById(parentId).isEmpty())
        {
            throw new ApplicationException(404001, 404, "Parent category not found!");
        }

        CategoryEntity categoryEntity = categoryMapper.toEnt(createCategoryRequest);
        categoryEntity.setIsDeleted(false);
        CategoryEntity createdCategoryEntity = categoryRepository.save(categoryEntity);

        return categoryMapper.toRes(createdCategoryEntity);
    }

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository.findByIsDeletedFalseOrIsDeletedIsNull()
                .stream()
                .map(categoryMapper::toRes)
                .toList();
    }
}
