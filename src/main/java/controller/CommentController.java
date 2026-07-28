package com.blog.blogapi.controller;

import com.blog.blogapi.dto.CommentDTO;
import com.blog.blogapi.entity.Comment;
import com.blog.blogapi.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin("*")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @GetMapping
    public List<CommentDTO> findAll() {

        return service.findAll()
                .stream()
                .map(CommentDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentDTO> findById(@PathVariable Long id) {

        Comment comment = service.findById(id);

        return ResponseEntity.ok(
                CommentDTO.fromEntity(comment)
        );
    }

    @GetMapping("/post/{postId}")
    public List<CommentDTO> findByPostId(@PathVariable Long postId) {

        return service.findByPostId(postId)
                .stream()
                .map(CommentDTO::fromEntity)
                .toList();
    }

    @PostMapping
    public ResponseEntity<CommentDTO> save(@RequestBody CommentDTO dto) {

        Comment comment = dto.toEntity();

        Comment saved = service.save(comment);

        return ResponseEntity.ok(
                CommentDTO.fromEntity(saved)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentDTO> update(
            @PathVariable Long id,
            @RequestBody CommentDTO dto) {

        Comment comment = dto.toEntity();

        Comment updated = service.update(id, comment);

        return ResponseEntity.ok(
                CommentDTO.fromEntity(updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}