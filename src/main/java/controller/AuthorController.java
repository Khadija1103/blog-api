package com.blog.blogapi.controller;

import com.blog.blogapi.dto.AuthorDTO;
import com.blog.blogapi.entity.Author;
import com.blog.blogapi.service.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@CrossOrigin("*")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }


    @GetMapping
    public List<AuthorDTO> findAll() {

        return service.findAll()
                .stream()
                .map(AuthorDTO::fromEntity)
                .toList();
    }


    @GetMapping("/{id}")
    public ResponseEntity<AuthorDTO> findById(@PathVariable Long id) {

        Author author = service.findById(id);

        return ResponseEntity.ok(
                AuthorDTO.fromEntity(author)
        );
    }


    @PostMapping
    public ResponseEntity<AuthorDTO> save(@RequestBody AuthorDTO dto) {

        Author author = dto.toEntity();

        Author saved = service.save(author);

        return ResponseEntity.ok(
                AuthorDTO.fromEntity(saved)
        );
    }


    @PutMapping("/{id}")
    public ResponseEntity<AuthorDTO> update(
            @PathVariable Long id,
            @RequestBody AuthorDTO dto) {

        Author author = dto.toEntity();

        Author updated = service.update(id, author);

        return ResponseEntity.ok(
                AuthorDTO.fromEntity(updated)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}