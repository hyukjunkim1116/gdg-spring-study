package com.gdg.choos_spring_study.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gdg.choos_spring_study.domain.Post;

public interface PostRepository extends JpaRepository<Post, Long> {
}
