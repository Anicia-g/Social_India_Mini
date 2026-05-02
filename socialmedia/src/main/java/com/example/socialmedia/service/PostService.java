package com.example.socialmedia.service;

import com.example.socialmedia.model.Post;
import com.example.socialmedia.model.User;
import com.example.socialmedia.repository.PostRepository;
import com.example.socialmedia.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostService(PostRepository postRepository,
                       UserRepository userRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    // ✅ Create post
    public Post createPost(Long userId, String content, String imageUrl) {
        User user = userRepository.findById(userId).orElseThrow();

        Post post = new Post(content, imageUrl, user);
        return postRepository.save(post);
    }

    // ✅ Like post
    public void likePost(Long postId, Long userId) {
        Post post = postRepository.findById(postId).orElseThrow();
        User user = userRepository.findById(userId).orElseThrow();

        post.getLikes().add(user);
        postRepository.save(post);
    }

    // ✅ Feed (posts from following)
    public List<Post> getFeed(Long userId) {
        User user = userRepository.findById(userId).orElseThrow();

        List<Post> feed = new ArrayList<>();

        for (User u : user.getFollowing()) {
            feed.addAll(u.getPosts());
        }

        return feed;
    }

    // ✅ Get all posts
    public List<Post> getPosts() {
        return postRepository.findAll();
    }
}