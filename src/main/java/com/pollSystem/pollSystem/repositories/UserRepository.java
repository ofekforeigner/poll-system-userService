package com.pollSystem.pollSystem.repositories;


import com.pollSystem.pollSystem.entities.User;

import java.util.List;

public interface UserRepository {
    User createUser(User user);
    User getUserById(Long id);
    List<User> getAllUsers();
    int updateUser(User user);
    int deleteUser(Long id);
    Boolean existsById(Long id);
}
