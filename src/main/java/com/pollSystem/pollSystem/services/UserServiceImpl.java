package com.pollSystem.pollSystem.services;

import com.pollSystem.pollSystem.clients.PollServiceClient;
import com.pollSystem.pollSystem.entities.User;
import com.pollSystem.pollSystem.repositories.UserRepositoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepositoryImpl userRepository;

    @Autowired
    PollServiceClient pollServiceClient;

    // CREATE
    public User createUser(User user) {
        return userRepository.createUser(user);
    }

    // READ
    public User getUserById(Long id) {
        return userRepository.getUserById(id);
    }

    // READ ALL
    public List<User> getAllUsers() {
        return userRepository.getAllUsers();
    }

    // UPDATE
    public User updateUser(Long id, User user) {
        user.setId(id);

        int rowsUpdated = userRepository.updateUser(user);

        if (rowsUpdated == 0) {
            throw new RuntimeException("User not found");
        }

        return user;
    }

    // DELETE
    public void deleteUser(Long userId) {

        // 1. Check if user exists
        User user = userRepository.getUserById(userId);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        // 2. Delete all user's answers from Poll Service
        pollServiceClient.deleteUserAnswers(userId);

        // 3. Delete user from User Service database
        userRepository.deleteUser(userId);
    }

    @Override
    public Boolean existsById(Long id) {
        return userRepository.existsById(id);
    }
}
