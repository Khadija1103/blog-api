package com.blog.blogapi.dto;

import com.blog.blogapi.entity.Author;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorDTO {

    private Long id;
    private String name;
    private String email;


    // Entity -> DTO
    public static AuthorDTO fromEntity(Author author) {

        return new AuthorDTO(
                author.getId(),
                author.getName(),
                author.getEmail()
        );
    }


    // DTO -> Entity
    public Author toEntity() {

        Author author = new Author();

        author.setId(this.id);
        author.setName(this.name);
        author.setEmail(this.email);

        return author;
    }
}