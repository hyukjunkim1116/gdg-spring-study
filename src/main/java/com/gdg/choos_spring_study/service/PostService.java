package com.gdg.choos_spring_study.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdg.choos_spring_study.dto.PostRequestDto;
import com.gdg.choos_spring_study.domain.Post;
import com.gdg.choos_spring_study.dto.PostResponseDto;
import com.gdg.choos_spring_study.dto.PostUpdateRequestDto;
import com.gdg.choos_spring_study.repository.PostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {
	private final PostRepository postRepository;

	@Transactional
	public PostResponseDto createPost(PostRequestDto postRequestDto) {
		Post post = new Post(
			postRequestDto.title(),
			postRequestDto.content(),
			postRequestDto.author()
		);

		Post savedPost = postRepository.save(post);

		return new PostResponseDto(
			savedPost.getId(),
			savedPost.getTitle(),
			savedPost.getContent(),
			savedPost.getAuthor(),
			savedPost.getCreatedDate()
		);
	}

	@Transactional(readOnly = true)
	public PostResponseDto getPostById(Long id) {
		Post post = postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("ID에 해당하는 게시글을 찾을 수 없습니다: " + id));

		return new PostResponseDto(
			post.getId(),
			post.getTitle(),
			post.getContent(),
			post.getAuthor(),
			post.getCreatedDate()
		);
	}
	@Transactional(readOnly = true)
	public List<PostResponseDto> getAllPosts() {
		return postRepository.findAll().stream()
			.map(PostResponseDto::new)
			.collect(Collectors.toList());
	}

	@Transactional
	public PostResponseDto updatePost(Long id, PostUpdateRequestDto requestDto) {
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("ID에 해당하는 게시글을 찾을 수 없습니다: " + id));

		post.update(requestDto.title(), requestDto.content());

		return new PostResponseDto(post);
	}

	@Transactional
	public void deletePost(Long id) {
		Post post = postRepository.findById(id)
			.orElseThrow(() -> new IllegalArgumentException("ID에 해당하는 게시글을 찾을 수 없습니다: " + id));
		postRepository.delete(post);
	}
}
