package org.example.dtn2509productservice.repository;

import org.example.dtn2509productservice.entity.ProductEntity;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, String>
{
    List<ProductEntity> findByIsDeletedFalseOrIsDeletedIsNull();

    List<ProductEntity> findByIdIn(List<String> ids);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from ProductEntity p where p.id in :ids and (p.isDeleted = false or p.isDeleted is null)")
    List<ProductEntity> findByIdInForUpdate(List<String> ids);
}
