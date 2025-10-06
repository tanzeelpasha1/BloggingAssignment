package com.blogging.one.services;

import java.util.List;

import com.blogging.one.payloads.CommentDto;

public interface CommentService {

	CommentDto createComment(CommentDto commentDto, Integer postId);
	void deleteComment(Integer commentId);
	
	CommentDto updateComment(CommentDto commentDto, Integer commentId);

    // get comment by id
    CommentDto getCommentById(Integer commentId);

    // get all comments by post
    List<CommentDto> getCommentsByPost(Integer postId);
}
