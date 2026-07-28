package com.nicolas.blog_api.service;

import com.nicolas.blog_api.dto.CommentDTO;
import com.nicolas.blog_api.model.Comment;
import com.nicolas.blog_api.model.Post;
import com.nicolas.blog_api.repository.CommentRepository;
import com.nicolas.blog_api.repository.PostRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentService(CommentRepository commentRepository, PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    public List<CommentDTO> getAllComments() {

        List<Comment> comments = commentRepository.findAll();
        List<CommentDTO> commentDTOs = new ArrayList<>();

        for (Comment comment : comments) {
            commentDTOs.add(CommentDTO.fromEntity(comment));
        }

        return commentDTOs;
    }

    public CommentDTO getCommentById(Long id) {

        Optional<Comment> comment = commentRepository.findById(id);

        if (comment.isPresent()) {
            return CommentDTO.fromEntity(comment.get());
        }

        return null;
    }

    @Transactional
    public CommentDTO createComment(CommentDTO commentDTO) {

        Optional<Post> post = postRepository.findById(commentDTO.getPostId());

        if (post.isEmpty()) {
            return null;
        }

        Comment comment = commentDTO.toEntity();
        comment.setPost(post.get());
        comment.setCreatedAt(LocalDateTime.now());

        Comment savedComment = commentRepository.save(comment);

        return CommentDTO.fromEntity(savedComment);
    }

    @Transactional
    public CommentDTO updateComment(Long id, CommentDTO commentDTO) {

        Optional<Comment> existingComment = commentRepository.findById(id);

        if (existingComment.isPresent()) {

            Comment comment = existingComment.get();

            comment.setText(commentDTO.getText());

            if (commentDTO.getPostId() != null) {

                Optional<Post> post = postRepository.findById(commentDTO.getPostId());

                if (post.isPresent()) {
                    comment.setPost(post.get());
                }
            }

            Comment updatedComment = commentRepository.save(comment);

            return CommentDTO.fromEntity(updatedComment);
        }

        return null;
    }

    @Transactional
    public boolean deleteComment(Long id) {

        Optional<Comment> comment = commentRepository.findById(id);

        if (comment.isPresent()) {
            commentRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public List<CommentDTO> getCommentsByPost(Long postId) {

        List<Comment> comments = commentRepository.findByPostId(postId);
        List<CommentDTO> commentDTOs = new ArrayList<>();

        for (Comment comment : comments) {
            commentDTOs.add(CommentDTO.fromEntity(comment));
        }

        return commentDTOs;
    }
}