package com.blogging.one.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogging.one.entities.Category;
import com.blogging.one.exceptions.ResourceNotFoundException;
import com.blogging.one.payloads.CategoryDto;
import com.blogging.one.repository.CategoryRepo;
import com.blogging.one.services.CategoryService;

@Service
public class CategoryImpl implements CategoryService{

	@Autowired
	private CategoryRepo categoryRepo;
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		// TODO Auto-generated method stub
		Category newCategory =  this.modelMapper.map(categoryDto, Category.class) ;
		Category savedCategory = this.categoryRepo.save(newCategory);
		return this.modelMapper.map(savedCategory, CategoryDto.class);
	}

	@Override
	public CategoryDto upateCategory(CategoryDto categoryDto, Integer Id) {
		// TODO Auto-generated method stub
		Category catToBeUpdated = this.categoryRepo.findById(Id)
				.orElseThrow(() -> new ResourceNotFoundException("Category", "Id",Id ));
		catToBeUpdated.setCategoryTitle(categoryDto.getCategoryTitle());
		catToBeUpdated.setCategoryDescription(categoryDto.getCategoryDescription());
		
		Category updatedCategory = this.categoryRepo.save(catToBeUpdated);
		
		return this.modelMapper.map(updatedCategory, CategoryDto.class) ;
	}

	@Override
	public void deleteCategory(Integer categoryId) {
		// TODO Auto-generated method stub
		this.categoryRepo.deleteById(categoryId);
	}

	@Override
	public CategoryDto getCategoryById(Integer categoryId) {
		// TODO Auto-generated method stub
		Category cat = this.categoryRepo.findById(categoryId)
				.orElseThrow(() -> new ResourceNotFoundException("category", "Id", categoryId)) ;
		return this.modelMapper.map(cat, CategoryDto.class);
	}

	@Override
	public List<CategoryDto> getAllCategories() {
		// TODO Auto-generated method stub
		List<Category> listOfCategories = this.categoryRepo.findAll();
		List<CategoryDto> listOfCategoryDtos =  listOfCategories.stream().map(cat-> this.modelMapper.map(cat, CategoryDto.class)).collect(Collectors.toList());
		return listOfCategoryDtos;
	}
	
	public Category dtoToCategory(CategoryDto categoryDto) {
		return this.modelMapper.map(categoryDto, Category.class);
	}
	public CategoryDto categoryToDto(Category category) {
		return this.modelMapper.map(category, CategoryDto.class);
	}
}
