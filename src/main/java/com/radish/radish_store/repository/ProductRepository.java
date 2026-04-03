package com.radish.radish_store.repository;

import com.radish.radish_store.repository.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {

    Optional<ProductEntity> findByIdAndActive(Long id,boolean isActive);
    List<ProductEntity> findByActive(boolean isActive);
    List<ProductEntity> findByNameLike(String start);
}
