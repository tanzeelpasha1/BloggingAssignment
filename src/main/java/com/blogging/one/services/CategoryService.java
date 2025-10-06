package com.blogging.one.services;

import java.util.List;

import org.springframework.context.annotation.ComponentScan;

import com.blogging.one.payloads.CategoryDto;


public interface CategoryService {

	//interface me by default public hote hain methods
	//create
	CategoryDto createCategory(CategoryDto categoryDto);
	
	//update
	CategoryDto upateCategory(CategoryDto categoryDto, Integer Id);
	//delete
	void deleteCategory(Integer categoryId);
	//get
	CategoryDto getCategoryById(Integer categoryId);
	//getAll
	List<CategoryDto> getAllCategories();
}
