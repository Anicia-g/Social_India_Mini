package com.example.socialmedia.service;

import com.example.socialmedia.model.User;
import com.example.socialmedia.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ✅ Get all users
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    // ✅ Register
    public User register(User user) {
        return userRepository.save(user);
    }

    // ✅ Login
    public User login(String username, String password) {
        return userRepository.findAll().stream()
                .filter(u -> u.getUsername().equals(username)
                        && u.getPassword().equals(password))
                .findFirst()
                .orElse(null);
    }

    // ✅ Follow user
    public void follow(Long userId, Long targetId) {
        User user = userRepository.findById(userId).orElseThrow();
        User target = userRepository.findById(targetId).orElseThrow();

        user.getFollowing().add(target);
        target.getFollowers().add(user);

        userRepository.save(user);
        userRepository.save(target);
    }
}