package org.example.dtn2509productservice.mapper;

import org.example.dtn2509productservice.dto.request.CreateCategoryRequest;
import org.example.dtn2509productservice.dto.response.CategoryResponse;
import org.example.dtn2509productservice.entity.CategoryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CategoryMapper
{
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "parent_id", source = "parentId")
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    CategoryEntity toEnt(CreateCategoryRequest createCategoryRequest);

    @Mapping(target = "parentId", source = "parent_id")
    CategoryResponse toRes(CategoryEntity categoryEntity);
}
