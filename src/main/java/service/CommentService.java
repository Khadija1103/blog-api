package com.blog.blogapi.service;

import com.blog.blogapi.entity.Comment;

import java.util.List;

public interface CommentService {

    List<Comment> findAll();

    Comment findById(Long id);

    List<Comment> findByPostId(Long postId);

    Comment save(Comment comment);

    Comment update(Long id, Comment comment);

    void deleteById(Long id);
}