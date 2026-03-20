package com.socialmedia.app;
import com.socialmedia.model.*;
import com.socialmedia.service.*;
import java.util.*;


public class SocialMediaApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<User> users = DataManager.loadUsers();

        ArrayList<Post> allPosts = DataManager.loadPosts(users);

        Admin admin = new Admin(0, "admin", "admin123");

        while (true) {

            System.out.println("\n1.Register 2.User Login 3.Admin Login 4.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:

                System.out.println("Enter user details to register:");

                System.out.print("Enter First Name:");
                String firstname=sc.nextLine();

                System.out.print("Enter Last Name:");
                String lastname=sc.nextLine();

                System.out.print("Enter Email:");
                String email=sc.nextLine();

                System.out.print("Enter Age:");
                int age=sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Gender (M/F/O):");
                char gender=sc.nextLine().charAt(0);

                System.out.print("Enter Date of Birth (dd-mm-yyyy):");
                String dob=sc.nextLine();

                System.out.print("Username: ");
                String u = sc.nextLine();

                boolean usernameExists=false;
                for(int i=0;i<users.size();i++){
                    if(users.get(i).getUsername().equals(u)){
                        usernameExists=true;
                        break;
                    }
                }

                if(usernameExists){
                    System.out.println("Username already exists. Please choose a different username.");
                    break;
                }

                System.out.print("Password: ");
                String p = sc.nextLine();



                User newUser = new User(users.size() + 1, u, p,firstname,lastname,email,age,gender,dob);
                users.add(newUser);
                DataManager.appendUser(newUser);
                System.out.println("Registered Successfully!");
                break;

                case 4:
                sc.close();
                System.exit(0);

                case 2:

                System.out.print("Username: ");
                String username = sc.nextLine();

                System.out.print("Password: ");
                String password = sc.nextLine();

                User loggedUser = null;

                for (int i = 0; i < users.size(); i++) {
                    if (users.get(i).getUsername().equals(username)
                            && users.get(i).checkPassword(password)) {
                        loggedUser = users.get(i);
                        break;
                    }
                }

                if (loggedUser != null) {
                    boolean login=true;
                    while (login) {

                        System.out.println("\n1.Create Post");
                        System.out.println("2.View My Posts");
                        System.out.println("3.Follow User");
                        System.out.println("4.Unfollow User");
                        System.out.println("5.Home Feed");
                        System.out.println("6.View Followers");
                        System.out.println("7.View Following");
                        System.out.println("8.View Notifications");
                        System.out.println("9.Logout");

                        int c = sc.nextInt();
                        sc.nextLine();

                        switch(c) {
                            case 1 -> {
                                System.out.print("Content: ");
                                String content = sc.nextLine();

                                if (loggedUser.createPost(content)) {

                                    Post newPost = loggedUser.getPost(loggedUser.getPostCount() - 1);
                                    allPosts.add(newPost);
                                    DataManager.appendPost(newPost);
                                    System.out.println("Post created successfully!");
                                } else {
                                    System.out.println("Unable to create post.");
                                }
                            }

                            case 2 -> {
                                if (loggedUser.getPostCount()==0){
                                    System.out.println("No posts yet.");
                                } else {
                                    for(int i=0;i<loggedUser.getPostCount();i++){
                                        System.out.println((i+1)+". "
                                                +loggedUser.getPost(i).getContent()
                                                +" | Likes: "
                                                +loggedUser.getPost(i).getLikes());
                                    }
                                    System.out.println("Select post number (0 to go back):");
                                    int index=sc.nextInt();
                                    if(index!=0){
                                        if(index>=1 && index<=loggedUser.getPostCount()){
                                            Post selectedPost=loggedUser.getPost(index-1);
                                            while (true) { 
                                                System.out.println("\n1.View Comments\n2.Back");
                                                int action=sc.nextInt();
                                                sc.nextLine();
                                                if(action==1){
                                                    selectedPost.viewComments();
                                                }
                                                else if(action==2){
                                                   break;
                                                }
                                            }
                                        } else {
                                            System.out.println("Invalid post number.");
                                        }
                                    }
                                }
                            }

                            case 3 -> {
                                System.out.print("Enter username to follow: ");
                                String name = sc.nextLine();

                                boolean found = false;

                                for (int i = 0; i < users.size(); i++) {
                                    if (users.get(i).getUsername().equals(name)) {

                                        if (loggedUser.followUser(users.get(i))) {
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

                            case 4 -> {
                                System.out.print("Enter username to unfollow: ");
                                String name2 = sc.nextLine();

                                boolean found2 = false;

                                for (int i = 0; i < users.size(); i++) {
                                    if (users.get(i).getUsername().equals(name2)) {

                                        if (loggedUser.unfollowUser(users.get(i))) {
                                            System.out.println("Unfollowed successfully!");
                                        } else {
                                            System.out.println("Unable to unfollow.");
                                        }

                                        found2 = true;
                                        break;
                                    }
                                }

                                if (!found2)
                                    System.out.println("User not found.");
                            }

                            case 5 -> {
                                if (allPosts.isEmpty()) {
                                    System.out.println("No posts available.");
                                } else {

                                    for (int i = 0; i < allPosts.size(); i++) {
                                        System.out.println((i + 1) + ". "
                                                + allPosts.get(i).getAuthor().getUsername()
                                                + ": "
                                                + allPosts.get(i).getContent()
                                                + " | Likes: "
                                                + allPosts.get(i).getLikes()
                                                + " | Posted At: "
                                                + allPosts.get(i).getFormattedTime());
                                    }
                                    System.out.println("Select post number (0 to go back):");
                                    int index2=sc.nextInt();
                                    sc.nextLine();

                                    if(index2!=0){
                                        if(index2>=1 && index2<=allPosts.size()){
                                            Post selectedPost2=allPosts.get(index2-1);
                                            while(true){
                                                System.out.println("\n1.Like\n2.Comment\n3.View Comments\n4.Back");
                                                int action=sc.nextInt();
                                                sc.nextLine();
                                                switch(action){
                                                    case 1 -> {
                                                        if(loggedUser.likePost(selectedPost2)){
                                                            System.out.println("Post liked!");
                                                        }
                                                        else{
                                                            System.out.println("Already liked or error.");
                                                        }
                                                    }
                                                    case 2 -> {
                                                        System.out.print("Enter comment:");
                                                        String text=sc.nextLine();
                                                        if(selectedPost2.addComment(loggedUser,text)){
                                                            System.out.println("Comment added!");
                                                        }
                                                        else{
                                                            System.out.println("Unable to comment.");
                                                        }
                                                    }
                                                    case 3 -> {
                                                        selectedPost2.viewComments();
                                                    }
                                                    case 4 -> {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            System.out.println("Invalid post number.");
                                        }
                                    }
                                }
                            }

                            case 6 -> {
                                if (loggedUser.getFollowersCount() == 0) {
                                    System.out.println("No followers yet.");
                                } else {
                                    for (int i = 0; i < loggedUser.getFollowersCount(); i++) {
                                        System.out.println(loggedUser.getFollower(i).getUsername());
                                    }
                                }
                            }

                            case 7 -> {
                                if (loggedUser.getFollowingCount() == 0) {
                                    System.out.println("Not following anyone.");
                                } else {
                                    for (int i = 0; i < loggedUser.getFollowingCount(); i++) {
                                        System.out.println(loggedUser.getFollowing(i).getUsername());
                                    }
                                }
                            }

                            case 8 -> loggedUser.viewNotifications();

                            case 9 -> {login=false;}
                        }
                    }

                } else {
                    System.out.println("Invalid Login");
                }
                break;

                case 3:

                System.out.print("Admin Username: ");
                String adminUsername = sc.nextLine();

                System.out.print("Admin Password: ");
                String adminPassword = sc.nextLine();

                if (admin.getUsername().equals(adminUsername)
                        && admin.checkPassword(adminPassword)) {

                    while (true) {

                        System.out.println("\n1.Remove User 2.Delete Post 3.Logout");
                        int c = sc.nextInt();
                        sc.nextLine();

                        switch (c) {
                            case 1 -> {
                                System.out.print("Enter username to remove: ");
                                String name = sc.nextLine();

                                boolean removed = false;

                                for (int i = 0; i < users.size(); i++) {

                                    if (users.get(i).getUsername().equals(name)) {

                                        admin.removeUser(users.get(i));
                                        users.remove(i);
                                        users.trimToSize();

                                        System.out.println("User removed successfully!");
                                        removed = true;
                                        break;
                                    }
                                }

                                if (!removed)
                                    System.out.println("User not found.");
                            }

                            case 2 -> {
                                if (allPosts.isEmpty()) {
                                    System.out.println("No posts available.");
                                } else {
                                    for (int i = 0; i < allPosts.size(); i++) {
                                        System.out.println((i + 1) + ". "
                                                + allPosts.get(i).getAuthor().getUsername()
                                                + ": "
                                                + allPosts.get(i).getContent());
                                    }

                                    System.out.print("Enter post number to delete: ");
                                    int index = sc.nextInt();
                                    sc.nextLine();

                                    if (index < 1 || index > allPosts.size()) {
                                        System.out.println("Invalid post number.");
                                    } else {
                                        Post postToDelete = allPosts.get(index - 1);
                                        User author = postToDelete.getAuthor();

                                        if (admin.deletePost(author, postToDelete)) {

                                            allPosts.remove(index - 1);

                                            System.out.println("Post deleted successfully!");
                                        } else {
                                            System.out.println("Unable to delete post.");
                                        }
                                    }
                                }
                            }

                            case 3 -> {
                                break;
                            }
                        }
                    }

                } else {
                    System.out.println("Invalid Admin Login");
                }
                break;

                default:
                System.out.println("Invalid choice.");
               
                 break;
            }
        }
    }
}