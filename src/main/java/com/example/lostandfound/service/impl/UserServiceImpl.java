package com.example.lostandfound.service.impl;

import com.example.lostandfound.model.Role;
import com.example.lostandfound.model.User;
import com.example.lostandfound.repository.UserRepository;
import com.example.lostandfound.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of UserService.
 * Handles user registration, retrieval, and listing.
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Registers a new user in the database.
     * @param user User entity to register
     * @return Registered user
     */
    @Override
    public User registerUser(User user) {
        // Encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Assign default role
        user.setRole(Role.ROLE_MEMBER);

        return userRepository.save(user);
    }

    /**
     * Finds a user by username.
     * @param username Username to search for
     * @return Optional<User>
     */
    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    /**
     * Retrieves all users.
     * @return List of all users
     */
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUserRole(Long userId, String roleStr) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        // Convert String to Role enum
        Role roleEnum;
        try {
            roleEnum = Role.valueOf(roleStr); // e.g., "ROLE_ADMIN" or "ROLE_MEMBER"
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid role: " + roleStr);
        }

        user.setRole(roleEnum);
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found with ID: " + userId);
        }
        userRepository.deleteById(userId);
    }
}
