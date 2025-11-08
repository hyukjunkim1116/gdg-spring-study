package com.gdg.choos_spring_study.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gdg.choos_spring_study.dto.PostRequestDto;
import com.gdg.choos_spring_study.dto.PostResponseDto;
import com.gdg.choos_spring_study.dto.PostUpdateRequestDto;
import com.gdg.choos_spring_study.service.PostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PostController {
	private final PostService postService;

	@PostMapping("/posts")
	public PostResponseDto createPost(@RequestBody PostRequestDto postRequestDto) {
		return postService.createPost(postRequestDto);
	}

	@GetMapping("/post/{id}")
	public PostResponseDto getPostById(@PathVariable Long id) {
		return postService.getPostById(id);
	}
	@GetMapping("/posts")
	public List<PostResponseDto> getAllPosts() {
		return postService.getAllPosts();
	}
	@PutMapping("/posts/{id}")
	public PostResponseDto updatePost(@PathVariable Long id, @RequestBody PostUpdateRequestDto requestDto) {
		return postService.updatePost(id, requestDto);
	}


	@DeleteMapping("/posts/{id}")
	public void deletePost(@PathVariable Long id) {
		postService.deletePost(id);
	}
}
