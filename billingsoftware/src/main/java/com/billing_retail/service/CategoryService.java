package com.billing_retail.service;

import java.util.List;

import com.billing_retail.io.CategoryRequest;
import com.billing_retail.io.CategoryResponse;

public interface CategoryService {
	
	CategoryResponse add(CategoryRequest request);
	
	List<CategoryResponse> read();
	
	void delete(String categoryId);
}
