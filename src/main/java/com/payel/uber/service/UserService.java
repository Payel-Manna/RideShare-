package com.payel.uber.service;

import com.payel.uber.model.User;

import java.util.Optional;

public interface UserService {
    User registerUser(User user);

    Optional<User> getUserByUsername(String username);

    boolean usernameExists(String username);
}
