package com.blog.blogapi.dto;

import com.blog.blogapi.entity.Comment;
import com.blog.blogapi.entity.Post;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommentDTO {

    private Long id;
    private String text;
    private LocalDateTime createdAt;
    private Long postId;


    // Entity -> DTO
    public static CommentDTO fromEntity(Comment comment) {

        return new CommentDTO(
                comment.getId(),
                comment.getText(),
                comment.getCreatedAt(),
                comment.getPost() != null
                        ? comment.getPost().getId()
                        : null
        );
    }


    // DTO -> Entity
    public Comment toEntity() {

        Comment comment = new Comment();

        comment.setId(this.id);
        comment.setText(this.text);


        // Fecha automática
        if (this.createdAt == null) {
            comment.setCreatedAt(LocalDateTime.now());
        } else {
            comment.setCreatedAt(this.createdAt);
        }


        // Relación con Post
        if (this.postId != null) {

            Post post = new Post();
            post.setId(this.postId);

            comment.setPost(post);
        }


        return comment;
    }
}