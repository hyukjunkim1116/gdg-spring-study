package com.gdg.choos_spring_study.dto;

import com.gdg.choos_spring_study.domain.Comment;

public record CommentResponseDto(Long id, String content, String author) {
	public CommentResponseDto(Comment comment) {
		this(comment.getId(), comment.getContent(), comment.getAuthor());
	}
}
