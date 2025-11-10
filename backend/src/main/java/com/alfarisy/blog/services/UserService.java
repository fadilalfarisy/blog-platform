package com.alfarisy.blog.services;

import com.alfarisy.blog.domain.entities.User;

import java.util.UUID;

public interface UserService {
    User findUserById(UUID id);
}
