package org.example.dtn2509productservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dtn2509productservice.dto.BaseResponse;
import org.example.dtn2509productservice.dto.request.CreateCategoryRequest;
import org.example.dtn2509productservice.dto.response.CategoryResponse;
import org.example.dtn2509productservice.service.ICategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/v1/categories")
public class CategoryController
{
    private final ICategoryService categoryService;

    @PostMapping
    public ResponseEntity<BaseResponse<CategoryResponse>> create(@RequestBody @Valid CreateCategoryRequest createCategoryRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(categoryService.create(createCategoryRequest), "Created"));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<CategoryResponse>>> getAll()
    {
        return ResponseEntity.ok(new BaseResponse<>(categoryService.getAll(), "Success"));
    }
}
