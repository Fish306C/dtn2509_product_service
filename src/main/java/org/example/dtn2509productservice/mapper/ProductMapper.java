package org.example.dtn2509productservice.mapper;

import org.example.dtn2509productservice.dto.request.CreateProductRequest;
import org.example.dtn2509productservice.dto.response.ProductResponse;
import org.example.dtn2509productservice.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper
{
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "categoryid", ignore = true)
    @Mapping(target = "isDeleted", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    ProductEntity toEnt(CreateProductRequest createProductRequest);

    @Mapping(target = "categoryId", source = "categoryid.id")
    ProductResponse toRes(ProductEntity productEntity);
}
