package com.blog.blogapi.controller;

import com.blog.blogapi.dto.PostDTO;
import com.blog.blogapi.entity.Post;
import com.blog.blogapi.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin("*")
public class PostController {

    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @GetMapping
    public List<PostDTO> findAll() {

        return service.findAll()
                .stream()
                .map(PostDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDTO> findById(@PathVariable Long id) {

        Post post = service.findById(id);

        return ResponseEntity.ok(
                PostDTO.fromEntity(post)
        );
    }

    @GetMapping("/author/{authorId}")
    public List<PostDTO> findByAuthorId(@PathVariable Long authorId) {

        return service.findByAuthorId(authorId)
                .stream()
                .map(PostDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public ResponseEntity<PostDTO> save(@RequestBody PostDTO dto) {

        Post post = dto.toEntity();

        Post saved = service.save(post);

        return ResponseEntity.ok(
                PostDTO.fromEntity(saved)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostDTO> update(
            @PathVariable Long id,
            @RequestBody PostDTO dto) {

        Post post = dto.toEntity();

        Post updated = service.update(id, post);

        return ResponseEntity.ok(
                PostDTO.fromEntity(updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}