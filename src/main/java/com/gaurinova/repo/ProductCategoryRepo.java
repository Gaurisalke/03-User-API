package com.gaurinova.repo;

import com.gaurinova.entity.ProductCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductCategoryRepo extends JpaRepository<ProductCategoryEntity,Integer> {
}
