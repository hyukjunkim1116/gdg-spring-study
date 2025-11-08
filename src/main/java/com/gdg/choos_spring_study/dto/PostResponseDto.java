package com.gdg.choos_spring_study.dto;

import java.time.LocalDateTime;

import com.gdg.choos_spring_study.domain.Post;

public record PostResponseDto(
	Long id,
	String title,
	String content,
	String author,
	LocalDateTime createdDate
) {
	// 엔티티를 DTO로 변환하는 생성자
	public PostResponseDto(Post post) {
		this(
			post.getId(),
			post.getTitle(),
			post.getContent(),
			post.getAuthor(),
			post.getCreatedDate()
		);
	}
}
