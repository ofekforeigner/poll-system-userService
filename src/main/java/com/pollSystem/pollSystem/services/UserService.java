package com.pollSystem.pollSystem.services;


import com.pollSystem.pollSystem.entities.User;

import java.util.List;

public interface UserService {
    // CREATE
    public User createUser(User user);

    // READ
    public User getUserById(Long id);

    // READ ALL
    public List<User> getAllUsers();

    // UPDATE
    public User updateUser(Long id, User user);

    // DELETE
    public void deleteUser(Long id);

    Boolean existsById(Long id);
}
