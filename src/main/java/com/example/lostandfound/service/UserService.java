package com.example.lostandfound.service;

import com.example.lostandfound.model.User;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for user-related operations.
 * Defines the contract for registering, retrieving, and listing users.
 */
public interface UserService {

    /**
     * Registers a new user in the system.
     * @param user User entity to register
     * @return Registered User
     */
    User registerUser(User user);

    /**
     * Finds a user by username.
     * @param username Username to search for
     * @return Optional containing the user if found
     */
    Optional<User> findByUsername(String username);

    /**
     * Retrieves all users.
     * @return List of all users
     */
    List<User> getAllUsers();

    User updateUserRole(Long userId, String role);

    void deleteUser(Long userId);
}
