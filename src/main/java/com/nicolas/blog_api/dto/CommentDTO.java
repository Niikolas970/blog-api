package com.nicolas.blog_api.dto;
import com.nicolas.blog_api.model.Comment;
import java.time.LocalDateTime;

public class CommentDTO {

    private Long id;
    private String text;
    private LocalDateTime createdAt;

    public CommentDTO() {
    }

    public CommentDTO(Long id, String text, LocalDateTime createdAt) {
        this.id = id;
        this.text = text;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static CommentDTO fromEntity(Comment comment) {
        return new CommentDTO(
                comment.getId(),
                comment.getText(),
                comment.getCreatedAt()
        );
    }

    public Comment toEntity() {
        Comment comment = new Comment();

        comment.setId(this.id);
        comment.setText(this.text);
        comment.setCreatedAt(this.createdAt);

        return comment;
    }

}