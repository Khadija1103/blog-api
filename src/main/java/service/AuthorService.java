package com.blog.blogapi.service;

import com.blog.blogapi.entity.Author;

import java.util.List;

public interface AuthorService {

    List<Author> findAll();

    Author findById(Long id);

    Author save(Author author);

    Author update(Long id, Author author);

    void deleteById(Long id);
}