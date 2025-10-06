package com.blogging.one.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogging.one.entities.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

}
