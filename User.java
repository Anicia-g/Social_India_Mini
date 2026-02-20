public class User {
    protected int id;
    protected String username;
    protected String password;
    protected User[] following;
    protected User[] followers;
    protected Post[] posts;
    protected Post[] likedPosts;
    protected int followersCount;
    protected int followingCount;
    protected int postCount;
    protected int likedPostCount;
    protected String[] notifications;
    protected int notificationCount;
    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
        following = new User[100];
        followers = new User[100];
        posts = new Post[100];
        likedPosts = new Post[100];
        notifications= new String[100];
        followersCount = 0;
        followingCount = 0;
        postCount = 0;
        likedPostCount = 0;
        notificationCount=0;
    }
    public String getUsername() {
    return username;
    }
    public boolean followUser(User user) {
        if (user == null || user == this)
            return false;
        for (int i = 0; i < followingCount; i++) {
            if (following[i] == user)
                return false;
        }
        if (followingCount >= following.length ||
                user.followersCount >= user.followers.length)
            return false;
        following[followingCount++] = user;
        user.followers[user.followersCount++] = this;
        return true;
    }
    public boolean unfollowUser(User user) {
        if (user == null || user == this)
            return false;
        int index = -1;
        for (int i = 0; i < followingCount; i++) {
            if (following[i] == user) {
                index = i;
                break;
            }
        }
        if (index == -1)
            return false;
        for (int i = index; i < followingCount - 1; i++) {
            following[i] = following[i + 1];
        }
        following[--followingCount] = null;
        for (int i = 0; i < user.followersCount; i++) {
            if (user.followers[i] == this) {
                for (int j = i; j < user.followersCount - 1; j++) {
                    user.followers[j] = user.followers[j + 1];
                }
                user.followers[--user.followersCount] = null;
                break;
            }
        }
        return true;
    } 
    public boolean createPost(String content) {
        if (content == null || content.trim().isEmpty())
            return false;
        if (postCount >= posts.length)
            return false;
        int postId = postCount + 1;
        Post newPost = new Post(postId, content, this);
        posts[postCount++] = newPost;
        return true;
    }
    public void viewPosts() {
        if (postCount == 0) {
            System.out.println("No posts yet.");
            return;
        }
        for (int i = 0; i < postCount; i++) {
            System.out.println((i + 1) + ". "
                    + posts[i].getContent()
                    + " | Likes: "
                    + posts[i].getLikes()
                    + " | Posted At: "
                    + posts[i].getFormattedTime());
        }
    }
    public boolean likePost(Post post) {
        if (post == null)
            return false;
        for (int i = 0; i < likedPostCount; i++) {
            if (likedPosts[i] == post)
                return false;
        }
        if (likedPostCount >= likedPosts.length)
            return false;
        post.like();
        User author=post.getAuthor();
        if(author!=this){
            author.notify(this.username+" liked your post:"+post.getContent()+" at"+post.getFormattedTime());
        }
        likedPosts[likedPostCount++] = post;
        return true;
    }
    public void notify(String message){
        if(notificationCount<notifications.length){
            notifications[notificationCount++]=message;
        }
    }
    public void viewNotifications(){
        if(notificationCount==0){
            System.out.println("No notifications.");
        } else {
            System.out.println("Notifications:");
            for(int i=0; i<notificationCount; i++){
                System.out.println((i+1)+". "+notifications[i]);
            }
            notificationCount=0;
        }
    }
}