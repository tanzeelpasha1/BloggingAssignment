package com.blogging.one.repository;
import com.blogging.one.entities.Category;
import com.blogging.one.entities.Post;
import com.blogging.one.entities.User;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepo extends JpaRepository<Post, Integer> {
	
	Page<Post> findByUser(User user, Pageable p);
	Page<Post> findByCategory(Category category, Pageable p);
	
	List<Post> findByTitleContaining(String title);
}
