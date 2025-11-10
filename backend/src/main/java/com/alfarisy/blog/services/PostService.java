package com.alfarisy.blog.services;

import com.alfarisy.blog.domain.dtos.PostRequest;
import com.alfarisy.blog.domain.entities.Post;
import com.alfarisy.blog.domain.entities.User;

import java.util.List;
import java.util.UUID;

public interface PostService {
    List<Post> getAllPost(UUID categoryId, UUID tagId);
    List<Post> getDraftPost(User user);
    Post getPostById(UUID id);
    Post createPost(User author, PostRequest postRequest);
    Post updatePost(UUID id, PostRequest postRequest);
    void deletePost(UUID id);
}
