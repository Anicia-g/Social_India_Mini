package com.socialmedia.model;
import java.text.*;
import java.util.*;

public class Post {
    private final int id;
    private final String content;
    private final User author;
    private final long timestamp;
    private int likes;
    private final ArrayList<Comment> comments;

    public Post(int id, String content, User author, long timestamp) {
        this.id = id;
        this.content = content;
        this.author = author;
        this.timestamp = timestamp;
        this.likes = 0;
        this.comments = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public User getAuthor() {
        return author;
    }

    public String getFormattedTime() {
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
    return sdf.format(new Date(timestamp));
    }

    public int getLikes() {
        return likes;
    }

    public void like() {
        likes++;
    }
    
    public Boolean addComment(User user,String content){
        if(user==null || content==null || content.trim().isEmpty()){
            return false;
        }
        comments.add(new Comment(user, content));
        if(author!=user){
            author.notify(user.getUsername()+" commented on your post:"+content+" at "+comments.get(comments.size()-1).getFormattedTime());
        }
        return true;
    }
     public void viewComments(){
        int commentCount = comments.size();
        if(commentCount==0){
            System.out.println("No comments yet.");
            return;
        }
        for (int i = 0; i < commentCount; i++) {
            System.out.println((i + 1) + ". "
                + comments.get(i).getAuthor().getUsername()
                + ": "
                + comments.get(i).getContent()
                + " | "
                + comments.get(i).getFormattedTime());
        }
    }
}