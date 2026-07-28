package com.blog.blogapi.service.impl;

import com.blog.blogapi.entity.Author;
import com.blog.blogapi.repository.AuthorRepository;
import com.blog.blogapi.service.AuthorService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository repository;

    public AuthorServiceImpl(AuthorRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Author> findAll() {
        return repository.findAll();
    }

    @Override
    public Author findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
    }

    @Override
    @Transactional
    public Author save(Author author) {
        return repository.save(author);
    }

    @Override
    @Transactional
    public Author update(Long id, Author author) {

        Author existente = findById(id);

        existente.setName(author.getName());
        existente.setEmail(author.getEmail());

        return repository.save(existente);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {

        findById(id);

        repository.deleteById(id);
    }
}