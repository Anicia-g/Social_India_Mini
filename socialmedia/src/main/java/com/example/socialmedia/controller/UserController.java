package com.example.socialmedia.controller;

import com.example.socialmedia.model.User;
import com.example.socialmedia.service.UserService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return service.login(user.getUsername(), user.getPassword()) != null
                ? "Login success"
                : "Invalid";
    }

    @PostMapping("/follow")
    public String follow(@RequestParam Long userId,
                         @RequestParam Long targetId) {

        service.follow(userId, targetId);
        return "Followed";
    }

    @GetMapping
    public List<User> getAll() {
        return service.getUsers();
    }
}