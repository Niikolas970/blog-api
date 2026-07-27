package com.nicolas.blog_api.dto;
import com.nicolas.blog_api.model.Post;
import java.time.LocalDateTime;

public class PostDTO {

    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;

    public PostDTO() {
    }

    public PostDTO(Long id, String title, String content, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public static PostDTO fromEntity(Post post) {
        return new PostDTO(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt()
        );
    }

    public Post toEntity() {
        Post post = new Post();

        post.setId(this.id);
        post.setTitle(this.title);
        post.setContent(this.content);
        post.setCreatedAt(this.createdAt);

        return post;
    }

}