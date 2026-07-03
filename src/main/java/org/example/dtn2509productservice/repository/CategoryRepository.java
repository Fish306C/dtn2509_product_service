package org.example.dtn2509productservice.repository;

import org.example.dtn2509productservice.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<CategoryEntity, String>
{
    List<CategoryEntity> findByIsDeletedFalseOrIsDeletedIsNull();
}
