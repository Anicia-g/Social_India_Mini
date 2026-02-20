import java.util.*;

public class SocialMediaApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User[] users = new User[100];
        int userCount = 0;

        Post[] allPosts = new Post[500];
        int totalPostCount = 0;

        Admin admin = new Admin(0, "admin", "admin123");

        while (true) {

            System.out.println("\n1.Register 2.User Login 3.Admin Login 4.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Username: ");
                String u = sc.nextLine();

                System.out.print("Password: ");
                String p = sc.nextLine();

                users[userCount] = new User(userCount + 1, u, p);
                userCount++;

                System.out.println("Registered Successfully!");
            }

            else if (choice == 2) {

                System.out.print("Username: ");
                String u = sc.nextLine();

                System.out.print("Password: ");
                String p = sc.nextLine();

                User loggedUser = null;

                for (int i = 0; i < userCount; i++) {
                    if (users[i].getUsername().equals(u)
                            && users[i].password.equals(p)) {
                        loggedUser = users[i];
                        break;
                    }
                }

                if (loggedUser != null) {

                    while (true) {

                        System.out.println("\n1.Create Post");
                        System.out.println("2.View My Posts");
                        System.out.println("3.Follow User");
                        System.out.println("4.Unfollow User");
                        System.out.println("5.View All Posts");
                        System.out.println("6.Like Post From Feed");
                        System.out.println("7.Comment on Post");
                        System.out.println("8.View Comments on Post");
                        System.out.println("9.View Followers");
                        System.out.println("10.View Following");
                        System.out.println("11.View Notifications");
                        System.out.println("12.Logout");

                        int c = sc.nextInt();
                        sc.nextLine();

                        if (c == 1) {

                            System.out.print("Content: ");
                            String content = sc.nextLine();

                            if (loggedUser.createPost(content)) {

                                allPosts[totalPostCount++] =
                                        loggedUser.posts[loggedUser.postCount - 1];

                                System.out.println("Post created successfully!");
                            } else {
                                System.out.println("Unable to create post.");
                            }
                        }

                        else if (c == 2) {
                            loggedUser.viewPosts();
                        }

                        else if (c == 3) {

                            System.out.print("Enter username to follow: ");
                            String name = sc.nextLine();

                            boolean found = false;

                            for (int i = 0; i < userCount; i++) {
                                if (users[i].getUsername().equals(name)) {

                                    if (loggedUser.followUser(users[i])) {
                                        System.out.println("Followed successfully!");
                                    } else {
                                        System.out.println("Unable to follow.");
                                    }

                                    found = true;
                                    break;
                                }
                            }

                            if (!found)
                                System.out.println("User not found.");
                        }

                        else if (c == 4) {

                            System.out.print("Enter username to unfollow: ");
                            String name = sc.nextLine();

                            boolean found = false;

                            for (int i = 0; i < userCount; i++) {
                                if (users[i].getUsername().equals(name)) {

                                    if (loggedUser.unfollowUser(users[i])) {
                                        System.out.println("Unfollowed successfully!");
                                    } else {
                                        System.out.println("Unable to unfollow.");
                                    }

                                    found = true;
                                    break;
                                }
                            }

                            if (!found)
                                System.out.println("User not found.");
                        }

                        else if (c == 5) {

                            if (totalPostCount == 0) {
                                System.out.println("No posts available.");
                            } else {

                                for (int i = 0; i < totalPostCount; i++) {
                                    System.out.println((i + 1) + ". "
                                            + allPosts[i].getAuthor().getUsername()
                                            + ": "
                                            + allPosts[i].getContent()
                                            + " | Likes: "
                                            + allPosts[i].getLikes()
                                            + " | Posted At: "
                                            + allPosts[i].getFormattedTime());
                                }
                            }
                        }

                        else if (c == 6) {

                            if (totalPostCount == 0) {
                                System.out.println("No posts available.");
                                continue;
                            }

                            for (int i = 0; i < totalPostCount; i++) {
                                System.out.println((i + 1) + ". "
                                        + allPosts[i].getAuthor().getUsername()
                                        + ": "
                                        + allPosts[i].getContent()
                                        + " | Likes: "
                                        + allPosts[i].getLikes());
                            }

                            System.out.print("Enter post number to like: ");
                            int index = sc.nextInt();
                            sc.nextLine();

                            if (index > 0 && index <= totalPostCount) {

                                if (loggedUser.likePost(allPosts[index - 1])) {
                                    System.out.println("Post liked!");
                                } else {
                                    System.out.println("Already liked or error.");
                                }

                            } else {
                                System.out.println("Invalid post number.");
                            }
                        }
                        else if(c==7){
                            if (totalPostCount == 0) {
                                System.out.println("No posts available.");
                                continue;
                            }
                            for (int i = 0; i < totalPostCount; i++) {
                                System.out.println((i + 1) + ". "
                                        + allPosts[i].getAuthor().getUsername()
                                        + ": "
                                        + allPosts[i].getContent());
                            }
                            System.out.print("Enter post number: ");
                            int index = sc.nextInt();
                            sc.nextLine();
                            if (index < 1 || index > totalPostCount) {
                                System.out.println("Invalid post number.");
                                continue;
                            }
                            System.out.print("Enter comment: ");
                            String text = sc.nextLine();
                            if (allPosts[index - 1].addComment(loggedUser, text)) {
                                System.out.println("Comment added!");
                            } else {
                                System.out.println("Unable to comment.");
                            }
                        }
                        else if(c==8){
                            if (totalPostCount == 0) {
                                System.out.println("No posts available.");
                                continue;
                            }
                            for (int i = 0; i < totalPostCount; i++) {
                                System.out.println((i + 1) + ". "
                                        + allPosts[i].getAuthor().getUsername()
                                        + ": "
                                        + allPosts[i].getContent());
                            }
                            System.out.print("Enter post number: ");
                            int index = sc.nextInt();
                            sc.nextLine();
 
                            if (index < 1 || index > totalPostCount) {
                                System.out.println("Invalid post number.");
                                continue;
                            }

                            allPosts[index - 1].viewComments();

                        }
                        else if (c == 9) {

                            if (loggedUser.followersCount == 0) {
                                System.out.println("No followers yet.");
                            } else {
                                for (int i = 0; i < loggedUser.followersCount; i++) {
                                    System.out.println(loggedUser.followers[i].getUsername());
                                }
                            }
                        }

                        else if (c == 10) {

                            if (loggedUser.followingCount == 0) {
                                System.out.println("Not following anyone.");
                            } else {
                                for (int i = 0; i < loggedUser.followingCount; i++) {
                                    System.out.println(loggedUser.following[i].getUsername());
                                }
                            }
                        }

                        else if (c == 11) {
                            loggedUser.viewNotifications();
                            
                        }

                        else if (c == 12) {
                            break;
                        }
                    }

                } else {
                    System.out.println("Invalid Login");
                }
            }

            else if (choice == 3) {

                System.out.print("Admin Username: ");
                String u = sc.nextLine();

                System.out.print("Admin Password: ");
                String p = sc.nextLine();

                if (admin.getUsername().equals(u)
                        && admin.password.equals(p)) {

                    while (true) {

                        System.out.println("\n1.Remove User 2.Delete Post 3.Logout");
                        int c = sc.nextInt();
                        sc.nextLine();

                        if (c == 1) {

                            System.out.print("Enter username to remove: ");
                            String name = sc.nextLine();

                            boolean removed = false;

                            for (int i = 0; i < userCount; i++) {

                                if (users[i].getUsername().equals(name)) {

                                    admin.removeUser(users, userCount, users[i]);
                                    userCount--;

                                    System.out.println("User removed successfully!");
                                    removed = true;
                                    break;
                                }
                            }

                            if (!removed)
                                System.out.println("User not found.");
                        }

                        else if (c == 2) {

                            if (totalPostCount == 0) {
                                System.out.println("No posts available.");
                                continue;
                            }

                            for (int i = 0; i < totalPostCount; i++) {
                                System.out.println((i + 1) + ". "
                                        + allPosts[i].getAuthor().getUsername()
                                        + ": "
                                        + allPosts[i].getContent());
                            }

                            System.out.print("Enter post number to delete: ");
                            int index = sc.nextInt();
                            sc.nextLine();

                            if (index < 1 || index > totalPostCount) {
                                System.out.println("Invalid post number.");
                                continue;
                            }

                            Post postToDelete = allPosts[index - 1];
                            User author = postToDelete.getAuthor();

                            if (admin.deletePost(author, postToDelete)) {

                                for (int i = index - 1; i < totalPostCount - 1; i++) {
                                    allPosts[i] = allPosts[i + 1];
                                }

                                allPosts[--totalPostCount] = null;

                                System.out.println("Post deleted successfully!");
                            } else {
                                System.out.println("Unable to delete post.");
                            }
                        }

                        else if (c == 3) {
                            break;
                        }
                    }

                } else {
                    System.out.println("Invalid Admin Login");
                }
            }

            else {
                break;
            }
        }

        sc.close();
    }
}