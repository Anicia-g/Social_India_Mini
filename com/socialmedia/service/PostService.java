package com.socialmedia.service;

import com.socialmedia.model.*;
import java.util.*;

public class PostService {

    private final List<Post> allPosts;

    public PostService(List<Post> allPosts) {
        this.allPosts = allPosts;
    }

    public boolean createPost(User user, String content) {
        if (user == null || content == null || content.trim().isEmpty())
            return false;

        if (user.createPost(content)) {
            Post newPost = user.getPost(user.getPostCount() - 1);
            allPosts.add(newPost);
            DataManager.appendPost(newPost);
            return true;
        }

        return false;
    }

    public boolean likePost(User user, Post post) {
        if (user == null || post == null)
            return false;

        return user.likePost(post);
    }

    public boolean commentPost(User user, Post post, String text) {
        if (user == null || post == null || text == null || text.trim().isEmpty())
            return false;

        return post.addComment(user, text);
    }

    public List<Post> getAllPosts() {
        return DataManager.loadPosts(DataManager.loadUsers());
    }

    public void addPost(Post post) {
        ArrayList<User> users = DataManager.loadUsers();
        ArrayList<Post> posts = DataManager.loadPosts(users);
        posts.add(post);
        DataManager.savePosts(posts);
    }
}
