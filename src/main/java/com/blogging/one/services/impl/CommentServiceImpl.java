package com.blogging.one.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogging.one.entities.Comment;
import com.blogging.one.entities.Post;
import com.blogging.one.exceptions.ResourceNotFoundException;
import com.blogging.one.payloads.CommentDto;
import com.blogging.one.payloads.PostDto;
import com.blogging.one.repository.CommentRepo;
import com.blogging.one.repository.PostRepo;
import com.blogging.one.services.CommentService;

@Service
public class CommentServiceImpl implements CommentService{
	
	@Autowired
	CommentRepo commentRepo;
	
	@Autowired
	PostRepo postRepo;
	@Autowired
	private ModelMapper modelMapper;

	@Override
	public CommentDto createComment(CommentDto commentDto, Integer postId) {
		// TODO Auto-generated method stub
		Post post = this.postRepo.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post", "postId", postId));
		Comment comment =  this.modelMapper.map(commentDto, Comment.class);
		comment.setPost(post);
		Comment savedComment = this.commentRepo.save(comment);
		return this.modelMapper.map(savedComment, CommentDto.class);
	}

	@Override
	public void deleteComment(Integer commentId) {
		// TODO Auto-generated method stub
		Comment comment = this.commentRepo.findById(commentId).orElseThrow(() -> new ResourceNotFoundException("Comment", "CommentId", commentId));
		this.commentRepo.delete(comment);
	}

	@Override
	public CommentDto updateComment(CommentDto commentDto, Integer commentId) {
		 Comment existingComment = this.commentRepo.findById(commentId)
	                .orElseThrow(() -> new ResourceNotFoundException("Comment", "commentId", commentId));

	        existingComment.setContent(commentDto.getContent());

	        Comment updatedComment = this.commentRepo.save(existingComment);
	        return this.modelMapper.map(updatedComment, CommentDto.class);
	}

	@Override
	public CommentDto getCommentById(Integer commentId) {
		 Comment comment = this.commentRepo.findById(commentId)
	                .orElseThrow(() -> new ResourceNotFoundException("Comment", "commentId", commentId));
	        return this.modelMapper.map(comment, CommentDto.class);
	}

	@Override
	public List<CommentDto> getCommentsByPost(Integer postId) {
		Post post = this.postRepo.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post", "postId", postId));

        List<Comment> comments = this.commentRepo.findByPost(post);

        return comments.stream()
                .map(c -> this.modelMapper.map(c, CommentDto.class))
                .collect(Collectors.toList());
	}
	
	
}
