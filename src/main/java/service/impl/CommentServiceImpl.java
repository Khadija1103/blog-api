package com.blog.blogapi.service.impl;

import com.blog.blogapi.entity.Comment;
import com.blog.blogapi.repository.CommentRepository;
import com.blog.blogapi.service.CommentService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository repository;

    public CommentServiceImpl(CommentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Comment> findAll() {
        return repository.findAll();
    }

    @Override
    public Comment findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comentario no encontrado"));
    }

    @Override
    public List<Comment> findByPostId(Long postId) {
        return repository.findByPostId(postId);
    }

    @Override
    @Transactional
    public Comment save(Comment comment) {
        return repository.save(comment);
    }

    @Override
    @Transactional
    public Comment update(Long id, Comment comment) {

        Comment existente = findById(id);

        existente.setText(comment.getText());
        existente.setCreatedAt(comment.getCreatedAt());
        existente.setPost(comment.getPost());

        return repository.save(existente);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {

        findById(id);

        repository.deleteById(id);
    }
}