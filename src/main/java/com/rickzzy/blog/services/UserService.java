package com.rickzzy.blog.services;

import com.rickzzy.blog.domain.entities.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
