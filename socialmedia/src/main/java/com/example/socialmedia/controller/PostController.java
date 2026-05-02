package com.example.socialmedia.controller;

import com.example.socialmedia.model.Post;
import com.example.socialmedia.service.PostService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService service;

    public PostController(PostService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Post create(@RequestParam Long userId,
                       @RequestParam String content,
                       @RequestParam String imageUrl) {

        return service.createPost(userId, content, imageUrl);
    }

    @PostMapping("/like")
    public String like(@RequestParam Long postId,
                       @RequestParam Long userId) {

        service.likePost(postId, userId);
        return "Liked";
    }

    @GetMapping("/feed")
    public List<Post> feed(@RequestParam Long userId) {
        return service.getFeed(userId);
    }
}