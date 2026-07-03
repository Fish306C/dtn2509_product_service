package org.example.dtn2509productservice.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dtn2509productservice.dto.BaseResponse;
import org.example.dtn2509productservice.dto.request.CreateProductRequest;
import org.example.dtn2509productservice.dto.request.LockProductRequest;
import org.example.dtn2509productservice.dto.request.ProductFilter;
import org.example.dtn2509productservice.dto.response.ProductResponse;
import org.example.dtn2509productservice.service.IProducService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/v1/products")
public class ProductController
{
    private final IProducService producService;

    @PostMapping
    public ResponseEntity<BaseResponse<ProductResponse>> create(@RequestBody @Valid CreateProductRequest createProductRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(producService.create(createProductRequest
        ), "Created"));
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<ProductResponse>>> getAll()
    {
        return ResponseEntity.ok(new BaseResponse<>(producService.getAll(), "Success"));
    }

    @PostMapping("/search")
    public ResponseEntity<BaseResponse<List<ProductResponse>>> search(@RequestBody @Valid ProductFilter productFilter)
    {
        return ResponseEntity.ok(new BaseResponse<>(producService.search(productFilter), "Success"));
    }

    @PutMapping("/lock")
    public ResponseEntity<BaseResponse<Boolean>> lockProducts(@RequestBody @Valid LockProductRequest lockProductRequest)
    {
        return ResponseEntity.ok(new BaseResponse<>(producService.lockProducts(lockProductRequest), "Success"));
    }
}
