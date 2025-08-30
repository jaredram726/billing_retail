package com.billing_retail.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.billing_retail.entity.CategoryEntity;
import com.billing_retail.io.CategoryRequest;
import com.billing_retail.io.CategoryResponse;
import com.billing_retail.repository.CategoryRepository;
import com.billing_retail.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{
	
	private final CategoryRepository categoryRepository;

	@Override
	public CategoryResponse add(CategoryRequest request) {
		CategoryEntity newCategory = convertToEntity(request);
		newCategory = categoryRepository.save(newCategory);
		return convertToResponse(newCategory);
	}

	private CategoryResponse convertToResponse(CategoryEntity newCategory) {
		return CategoryResponse.builder()
				.categoryId(newCategory.getCategoryId())
				.name(newCategory.getName())
				.description(newCategory.getDescription())
				.bgColor(newCategory.getBgColor())
				.imgUrl(newCategory.getImgUrl())
				.createdAt(newCategory.getCreatedAt())
				.updatedAt(newCategory.getUpdatedAt())
				.build();
	}

	private CategoryEntity convertToEntity(CategoryRequest request) {
		return CategoryEntity.builder()
		.categoryId(UUID.randomUUID().toString())
		.name(request.getName())
		.description(request.getDescription())
		.bgColor(request.getBgColor())
		.build();
	}

	@Override
	public List<CategoryResponse> read() {
		return categoryRepository.findAll()
		.stream()
		.map(categoryEntity -> convertToResponse(categoryEntity))
		.collect(Collectors.toList());
	}

	@Override
	public void delete(String categoryId) {
		CategoryEntity existingCategory = categoryRepository.findByCategoryId(categoryId)
			.orElseThrow(() -> new RuntimeException("Category not found: " + categoryId));
		categoryRepository.delete(existingCategory);
	}

}
