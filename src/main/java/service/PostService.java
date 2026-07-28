package com.blog.blogapi.service;

import com.blog.blogapi.entity.Post;

import java.util.List;

public interface PostService {

    List<Post> findAll();

    Post findById(Long id);

    List<Post> findByAuthorId(Long authorId);

    Post save(Post post);

    Post update(Long id, Post post);

    void deleteById(Long id);
}