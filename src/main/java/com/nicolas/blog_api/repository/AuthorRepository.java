package com.nicolas.blog_api.repository;

import com.nicolas.blog_api.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}