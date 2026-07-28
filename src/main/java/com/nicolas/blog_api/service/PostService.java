package com.nicolas.blog_api.service;

import com.nicolas.blog_api.dto.PostDTO;
import com.nicolas.blog_api.model.Author;
import com.nicolas.blog_api.model.Post;
import com.nicolas.blog_api.repository.AuthorRepository;
import com.nicolas.blog_api.repository.PostRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final AuthorRepository authorRepository;

    public PostService(PostRepository postRepository, AuthorRepository authorRepository) {
        this.postRepository = postRepository;
        this.authorRepository = authorRepository;
    }

    public List<PostDTO> getAllPosts() {
        List<Post> posts = postRepository.findAll();
        List<PostDTO> postDTOs = new ArrayList<>();

        for (Post post : posts) {
            postDTOs.add(PostDTO.fromEntity(post));
        }

        return postDTOs;
    }

    public PostDTO getPostById(Long id) {
        Optional<Post> post = postRepository.findById(id);
        return post.map(PostDTO::fromEntity).orElse(null);
    }

    @Transactional
    public PostDTO createPost(PostDTO postDTO) {

        Author author = authorRepository.findById(postDTO.getAuthorId())
                .orElseThrow(() -> new RuntimeException(
                        "No existe un autor con ID: " + postDTO.getAuthorId()));

        Post post = postDTO.toEntity();

        post.setAuthor(author);
        post.setCreatedAt(LocalDateTime.now());

        Post savedPost = postRepository.save(post);

        return PostDTO.fromEntity(savedPost);
    }

    @Transactional
    public PostDTO updatePost(Long id, PostDTO postDTO) {

        Optional<Post> existingPost = postRepository.findById(id);

        if (existingPost.isEmpty()) {
            return null;
        }

        Post post = existingPost.get();

        post.setTitle(postDTO.getTitle());
        post.setContent(postDTO.getContent());

        if (postDTO.getCreatedAt() != null) {
            post.setCreatedAt(postDTO.getCreatedAt());
        }

        if (postDTO.getAuthorId() != null) {

            Author author = authorRepository.findById(postDTO.getAuthorId())
                    .orElseThrow(() -> new RuntimeException(
                            "No existe un autor con ID: " + postDTO.getAuthorId()));

            post.setAuthor(author);
        }

        Post updatedPost = postRepository.save(post);

        return PostDTO.fromEntity(updatedPost);
    }

    @Transactional
    public boolean deletePost(Long id) {

        if (!postRepository.existsById(id)) {
            return false;
        }

        postRepository.deleteById(id);
        return true;
    }

    public List<PostDTO> getPostsByAuthor(Long authorId) {

        List<Post> posts = postRepository.findByAuthorId(authorId);
        List<PostDTO> postDTOs = new ArrayList<>();

        for (Post post : posts) {
            postDTOs.add(PostDTO.fromEntity(post));
        }

        return postDTOs;
    }
}