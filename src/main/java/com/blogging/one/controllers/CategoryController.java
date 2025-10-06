package com.blogging.one.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.blogging.one.payloads.ApiResponse;
import com.blogging.one.payloads.CategoryDto;
import com.blogging.one.services.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
	@Autowired
	private CategoryService categoryService;
	//create
	@PostMapping
	public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto catDto){
		CategoryDto createdCat = this.categoryService.createCategory(catDto);
		return new ResponseEntity<>(createdCat, HttpStatus.CREATED);
	}
	//update
	@PutMapping("/update/{id}")
	public ResponseEntity<CategoryDto> updateCategory(@PathVariable int id, @Valid @RequestBody CategoryDto cat){
		CategoryDto updatedcat = this.categoryService.upateCategory(cat, id);
		return new ResponseEntity<>(updatedcat, HttpStatus.OK);
	}
	

	//delete
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ApiResponse> deleteCategory(@PathVariable int id) {
		this.categoryService.deleteCategory(id);
		return new ResponseEntity<>(new ApiResponse("Category deleted successfully", true), HttpStatus.OK);
	}
	//get
	@GetMapping("{id}")
	public ResponseEntity<CategoryDto> getCategoryById(@PathVariable int id){
		CategoryDto cat = this.categoryService.getCategoryById(id);
		return new ResponseEntity<>(cat, HttpStatus.OK);
	}
	//getall
	@GetMapping
	public ResponseEntity<List> getCategories(){
		List<CategoryDto> listOfCats = this.categoryService.getAllCategories();
		return new ResponseEntity<>(listOfCats, HttpStatus.OK);
	}
}
