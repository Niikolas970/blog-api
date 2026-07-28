package com.nicolas.blog_api.service;

import com.nicolas.blog_api.dto.PostDTO;
import com.nicolas.blog_api.model.Author;
import com.nicolas.blog_api.model.Post;
import com.nicolas.blog_api.repository.PostRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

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

        if (post.isPresent()) {
            return PostDTO.fromEntity(post.get());
        }

        return null;
    }

    @Transactional
    public PostDTO createPost(PostDTO postDTO) {

        Optional<Author> author = authorRepository.findById(postDTO.getAuthorId());

        if (author.isEmpty()) {
            return null;
        }

        Post post = postDTO.toEntity();
        post.setAuthor(author.get());

        Post savedPost = postRepository.save(post);

        return PostDTO.fromEntity(savedPost);
    }

    @Transactional
    public PostDTO updatePost(Long id, PostDTO postDTO) {

        Optional<Post> existingPost = postRepository.findById(id);

        if (existingPost.isPresent()) {

            Post post = existingPost.get();

            post.setTitle(postDTO.getTitle());
            post.setContent(postDTO.getContent());
            post.setCreatedAt(postDTO.getCreatedAt());

            if (postDTO.getAuthorId() != null) {

                Optional<Author> author = authorRepository.findById(postDTO.getAuthorId());

                if (author.isPresent()) {
                    post.setAuthor(author.get());
                }
            }

            Post updatedPost = postRepository.save(post);

            return PostDTO.fromEntity(updatedPost);
        }

        return null;
    }

    @Transactional
    public boolean deletePost(Long id) {

        Optional<Post> post = postRepository.findById(id);

        if (post.isPresent()) {
            postRepository.deleteById(id);
            return true;
        }

        return false;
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