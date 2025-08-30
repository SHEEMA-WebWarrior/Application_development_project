package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

public class UserService {

    private final UserRepository user;

    public UserService(UserRepository user) {
        this.user = user;
    }

    public User save(User u) {
        return user.save(u);
    }

    public Optional<User> findById(Long id) {
        return user.findById(id);
    }

    public List<User> findByName(String name) {
        return user.findByName(name);
    }

    public User findByEmail(String email) {
        return user.findByEmail(email);
    }

    public List<User> findByRole(String role) {
        return user.findByRole(role);
    }

    public String deleteAll() {
        user.deleteAll();
        return "All records have been deleted!";
    }

    public String deleteById(Long id) {
        if (user.existsById(id)) {
            user.deleteById(id);
            return "Deleted id : " + id;
        } else {
            return "User with id " + id + " not found!";
        }
    }

    public String updateById(Long id, User newUserData) {
        Optional<User> existing = user.findById(id);
        if (existing.isPresent()) {
            User u = existing.get();
            u.setName(newUserData.getName());
            u.setEmail(newUserData.getEmail());
            u.setPassword(newUserData.getPassword());
            u.setRole(newUserData.getRole());
            user.save(u);
            return "User updated successfully with id: " + id;
        } else {
            return "User with id " + id + " not found!";
        }
    }

    // 🔹 Update User by Name
    public String updateByName(String name, User newUserData) {
        List<User> users = user.findByName(name);
        if (!users.isEmpty()) {
            for (User u : users) {
                u.setEmail(newUserData.getEmail());
                u.setPassword(newUserData.getPassword());
                u.setRole(newUserData.getRole());
                user.save(u);
            }
            return "User(s) updated successfully with name: " + name;
        } else {
            return "No users found with name: " + name;
        }
    }

    // 🔹 Update User by Email
    public String updateByEmail(String email, User newUserData) {
        User existing = user.findByEmail(email);
        if (existing != null) {
            existing.setName(newUserData.getName());
            existing.setPassword(newUserData.getPassword());
            existing.setRole(newUserData.getRole());
            user.save(existing);
            return "User updated successfully with email: " + email;
        } else {
            return "User with email " + email + " not found!";
        }
    }
}
