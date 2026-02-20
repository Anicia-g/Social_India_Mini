import java.text.*;
import java.util.*;

public class Post {
    private int id;
    private String content;
    private User author;
    private long timestamp;
    private int likes;
    private Comment[] comments;
    private int commentCount;

    public Post(int id, String content, User author) {
        this.id = id;
        this.content = content;
        this.author = author;
        this.timestamp = System.currentTimeMillis();
        this.likes = 0;
        comments = new Comment[100];
        commentCount = 0;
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
        if(commentCount>=comments.length){
            return false;
        }
        comments[commentCount++] = new Comment(user, content);
        if(author!=user){
            author.notify(user.getUsername()+" commented on your post:"+content+" at "+comments[commentCount-1].getFormattedTime());
        }
        return true;
    }
     public void viewComments(){
        if(commentCount==0){
            System.out.println("No comments yet.");
            return;
        }
        for (int i = 0; i < commentCount; i++) {
            System.out.println((i + 1) + ". "
                + comments[i].getAuthor().getUsername()
                + ": "
                + comments[i].getContent()
                + " | "
                + comments[i].getFormattedTime());
        }
    }
}