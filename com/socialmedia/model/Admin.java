package com.socialmedia.model;

public class Admin extends User {

    public Admin(int id, String username, String password) {
        super(id, username, password, "Admin", "User", "admin@socialmedia.com", 30, 'M', "01-01-1990");
    }

    
    public boolean deletePost(User user, Post post) {
        if (user == null || post == null)
            return false;

        return user.removePost(post);
    }

    
    public boolean removeUser(User target) {
        if (target == null)
            return false;

        
        while (target.getFollowersCount() > 0) {
            User follower = target.getFollower(0);
            follower.unfollowUser(target);
        }

        
        while (target.getFollowingCount() > 0) {
            User following = target.getFollowing(0);
            target.unfollowUser(following);
        }

        return true;
    }
}