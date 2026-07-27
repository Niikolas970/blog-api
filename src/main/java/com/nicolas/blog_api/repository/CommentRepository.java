package com.nicolas.blog_api.repository;

import com.nicolas.blog_api.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}