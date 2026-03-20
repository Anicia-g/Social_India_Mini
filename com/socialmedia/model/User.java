package com.socialmedia.model;

import java.util.ArrayList;
import java.util.LinkedHashSet;

public class User {

    private final int id;
    private final String username;
    private final String password;
    private final String firstname;
    private final String lastname;
    private final String email;
    private final int age;
    private final char gender;
    private final String dob;

    private final LinkedHashSet<User> following;
    private final LinkedHashSet<User> followers;
    private final ArrayList<Post> posts;
    private final ArrayList<Post> likedPosts;
    private final ArrayList<String> notifications;

    public User(int id, String username, String password,String firstname,String lastname,String email,int age,char gender,String dob) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.firstname=firstname;
        this.lastname=lastname;
        this.email=email;
        this.age=age;
        this.gender=gender;
        this.dob=dob;

        following = new LinkedHashSet<>();
        followers = new LinkedHashSet<>();
        posts = new ArrayList<>();
        likedPosts = new ArrayList<>();
        notifications = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String inputPassword) {
        return password.equals(inputPassword);
    }

    
    public boolean followUser(User user) {
        if (user == null || user == this) return false;
        if (following.contains(user)) return false;

        following.add(user);
        user.followers.add(this);
        return true;
    }

    public boolean unfollowUser(User user) {
        if (user == null) return false;

        if (following.remove(user)) {
            user.followers.remove(this);
            return true;
        }

        return false;
    }

    
    public boolean createPost(String content) {
        if (content == null || content.trim().isEmpty())
            return false;

        int postId = posts.size() + 1;
        Post newPost = new Post(postId, content, this, System.currentTimeMillis());
        posts.add(newPost);
        return true;
    }

    public void viewPosts() {
        if (posts.isEmpty()) {
            System.out.println("No posts yet.");
            return;
        }

        for (int i = 0; i < posts.size(); i++) {
            Post p = posts.get(i);
            System.out.println((i + 1) + ". "
                    + p.getContent()
                    + " | Likes: "
                    + p.getLikes()
                    + " | Posted At: "
                    + p.getFormattedTime());
        }
    }

    public Post getPost(int index) {
        if (index >= 0 && index < posts.size())
            return posts.get(index);
        return null;
    }

    public int getPostCount() {
        return posts.size();
    }

    
    public boolean likePost(Post post) {
        if (post == null) return false;
        if (likedPosts.contains(post)) return false;

        post.like();

        User author = post.getAuthor();
        if (author != this) {
            author.notify(this.username + 
                " liked your post: " + 
                post.getContent() + 
                " at " + 
                post.getFormattedTime());
        }

        likedPosts.add(post);
        return true;
    }

    
    public void notify(String message) {
        notifications.add(message);
    }

    public void viewNotifications() {
        if (notifications.isEmpty()) {
            System.out.println("No notifications.");
            return;
        }

        System.out.println("Notifications:");
        for (int i = 0; i < notifications.size(); i++) {
            System.out.println((i + 1) + ". " + notifications.get(i));
        }

        notifications.clear();
    }

    
    public int getFollowersCount() {
        return followers.size();
    }

    public User getFollower(int index) {
        if (index >= 0 && index < followers.size()) {
            int i = 0;
            for (User u : followers) {
                if (i == index) return u;
                i++;
            }
        }
        return null;
    }

    public int getFollowingCount() {
        return following.size();
    }

    public User getFollowing(int index) {
        if (index >= 0 && index < following.size()) {
            int i = 0;
            for (User u : following) {
                if (i == index) return u;
                i++;
            }
        }
        return null;
    }
    public boolean removePost(Post post) {
        return posts.remove(post);
    }

    public String getFirstName(){
        return firstname;
    }

    public String getLastName(){
        return lastname;
    }

    public String getEmail(){
        return email;
    }

    public int getAge(){
        return age;
    }

    public char getGender(){
        return gender;
    }

    public String getDOB(){
        return dob;
    }

    public int getId(){
        return id;
    }

    public String getPassword(){
        return password;
    }

    
}