package com.blog.blogapi.service.impl;

import com.blog.blogapi.entity.Post;
import com.blog.blogapi.repository.PostRepository;
import com.blog.blogapi.service.PostService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository repository;

    public PostServiceImpl(PostRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Post> findAll() {
        return repository.findAll();
    }

    @Override
    public Post findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));
    }

    @Override
    public List<Post> findByAuthorId(Long authorId) {
        return repository.findByAuthorId(authorId);
    }

    @Override
    @Transactional
    public Post save(Post post) {
        return repository.save(post);
    }

    @Override
    @Transactional
    public Post update(Long id, Post post) {

        Post existente = findById(id);

        existente.setTitle(post.getTitle());
        existente.setContent(post.getContent());
        existente.setCreatedAt(post.getCreatedAt());
        existente.setAuthor(post.getAuthor());

        return repository.save(existente);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {

        findById(id);

        repository.deleteById(id);
    }
}