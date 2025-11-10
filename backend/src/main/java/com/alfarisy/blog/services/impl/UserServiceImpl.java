package com.alfarisy.blog.services.impl;

import com.alfarisy.blog.domain.entities.User;
import com.alfarisy.blog.repositories.UserRepository;
import com.alfarisy.blog.services.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    final private UserRepository userRepository;

    @Override
    public User findUserById(UUID id){
        return userRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id " + id));

    }
}
