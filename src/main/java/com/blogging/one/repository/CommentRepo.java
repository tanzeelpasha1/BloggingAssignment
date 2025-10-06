package com.blogging.one.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogging.one.entities.Comment;
import com.blogging.one.entities.Post;

public interface CommentRepo extends JpaRepository<Comment, Integer>{
	
	List<Comment> findByPost(Post post);
}
