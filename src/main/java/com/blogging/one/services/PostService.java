package com.blogging.one.services;

import java.util.List;

import com.blogging.one.entities.Post;
import com.blogging.one.payloads.PostDto;
import com.blogging.one.payloads.PostResponse;

public interface PostService {
	
	//create
	PostDto createPost(PostDto postDto, Integer userId, Integer CategoryId);
	
	//update
	PostDto updatePost(PostDto postDto, Integer PostId);
	
	//delete
	void deletePost(Integer PostId);
	
	//get all Posts
	PostResponse getAllPost(Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
	
	//get by Id
	PostDto getPostById(Integer id);
	
	//get by User 
	PostResponse getPostsByUser(Integer userId,Integer pageNumber, Integer pageSize);
	//get All posts by Category
	PostResponse getPostsByCategory(Integer categoryId, Integer pageNumber, Integer pageSize);
	
	List<PostDto> searchPosts(String keyword);
}
