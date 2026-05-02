package com.socialmedia.service;

import com.socialmedia.model.User;
import java.util.*;

public class UserService {
    private final List<User> users;
    
    public UserService(List<User> users){
        this.users = users;
    }
    
    public User login(String username, String password){
        if (username == null || password == null) {
            return null;
        }
        for(User u : users){
            if(u.getUsername().equals(username) && u.checkPassword(password)){
                return u;
            }
        }
        return null;
    }

    public boolean follow(User loggedUser, User targetUser){
        if (loggedUser == null || targetUser == null) {
            return false;
        }
        if (loggedUser.followUser(targetUser)) {
            DataManager.saveFollowing(loggedUser);
            DataManager.saveFollowers(targetUser);
            return true;
        }
        return false;
    }

    public boolean unfollow(User loggedUser, String targetUsername) {
        if (loggedUser == null || targetUsername == null) {
            return false;
        }
        for (User u : users) {
            if (u.getUsername().equals(targetUsername)) {
                if (loggedUser.unfollowUser(u)) {
                    DataManager.saveFollowing(loggedUser);
                    DataManager.saveFollowers(u);
                    return true;
                }
            }
        }
        return false;
    }
    public List<User> getAllUsers() {
        return DataManager.loadUsers();
    }

    public void addUser(User user) {
        ArrayList<User> users = DataManager.loadUsers();
        users.add(user);
        DataManager.saveUsers(users);
    }
}