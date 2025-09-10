package com.mlms.service;

import com.mlms.dao.UserDAO;
import com.mlms.model.User;
import java.util.Optional;

public class UserService {
    private final UserDAO userDAO;

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public User registerUser(User user) {
        // Logic for user registration
        return userDAO.createUser(user);
    }

    public Optional<User> authenticateUser(String username, String password) {
        // Logic for user authentication
        return userDAO.findUserByUsernameAndPassword(username, password);
    }

    public void updateUserRole(int userId, String newRole) {
        // Logic for updating user role
        userDAO.updateUserRole(userId, newRole);
    }

    public Optional<User> getUserById(int userId) {
        // Logic for retrieving user by ID
        return userDAO.findUserById(userId);
    }
}