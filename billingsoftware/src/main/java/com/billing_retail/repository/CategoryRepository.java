package com.billing_retail.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.billing_retail.entity.CategoryEntity;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long>{	
	
	Optional<CategoryEntity> findByCategoryId(String categoryId);
}
