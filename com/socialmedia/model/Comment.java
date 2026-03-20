package com.socialmedia.model;
import java.text.*;
import java.util.*;

public class Comment {
    private User author;
    private String content;
    private long timestamp;

    public Comment(User author,String content){
        this.author=author;
        this.content=content;
        this.timestamp=System.currentTimeMillis();
    }

     public User getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    public String getFormattedTime() {
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
    return sdf.format(new Date(timestamp));
    }

}
