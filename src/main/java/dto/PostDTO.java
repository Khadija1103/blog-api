package com.blog.blogapi.dto;

import com.blog.blogapi.entity.Author;
import com.blog.blogapi.entity.Post;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {

    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private Long authorId;


    // Entity -> DTO
    public static PostDTO fromEntity(Post post) {

        return new PostDTO(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt(),
                post.getAuthor() != null
                        ? post.getAuthor().getId()
                        : null
        );
    }


    // DTO -> Entity
    public Post toEntity() {

        Post post = new Post();

        post.setId(this.id);
        post.setTitle(this.title);
        post.setContent(this.content);

        if (this.createdAt == null) {
            post.setCreatedAt(LocalDateTime.now());
        } else {
            post.setCreatedAt(this.createdAt);
        }


        if (this.authorId != null) {

            Author author = new Author();
            author.setId(this.authorId);

            post.setAuthor(author);
        }

        return post;
    }
}