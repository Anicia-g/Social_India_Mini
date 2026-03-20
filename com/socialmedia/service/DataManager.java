package com.socialmedia.service;

import com.socialmedia.model.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class DataManager {

    private static final String USER_FILE = "users.txt";
    private static final String POST_FILE = "posts.txt";

    public static void appendUser(User user) {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(USER_FILE, true))) {

            writer.write(
                    user.getId() + "|" +
                    user.getUsername() + "|" +
                    user.getPassword() + "|" +
                    user.getFirstName() + "|" +
                    user.getLastName() + "|" +
                    user.getEmail() + "|" +
                    user.getAge() + "|" +
                    user.getGender() + "|" +
                    user.getDOB()
            );
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    public static void appendPost(Post post) {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(POST_FILE, true))) {

            writer.write(
                    post.getId() + "|" +
                    post.getAuthor().getUsername() + "|" +
                    post.getContent() + "|" +
                    post.getLikes() + "|" +
                    post.getFormattedTime()
            );
            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving post: " + e.getMessage());
        }
    }

    public static void rewriteUsers(ArrayList<User> users) {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(USER_FILE))) {

            for (User user : users) {
                writer.write(
                        user.getId() + "|" +
                        user.getUsername() + "|" +
                        user.getPassword() + "|" +
                        user.getFirstName() + "|" +
                        user.getLastName() + "|" +
                        user.getEmail() + "|" +
                        user.getAge() + "|" +
                        user.getGender() + "|" +
                        user.getDOB()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error rewriting users: " + e.getMessage());
        }
    }

    public static void rewritePosts(ArrayList<Post> posts) {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(POST_FILE))) {

            for (Post post : posts) {
                writer.write(
                        post.getId() + "|" +
                        post.getAuthor().getUsername() + "|" +
                        post.getContent() + "|" +
                        post.getLikes() + "|" +
                        post.getFormattedTime()
                );
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error rewriting posts: " + e.getMessage());
        }
    }

    public static ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();

        File file = new File(USER_FILE);
        if (!file.exists()) return users;

        try (BufferedReader reader =
                new BufferedReader(new FileReader(USER_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                int id = Integer.parseInt(parts[0]);
                String username = parts[1];
                String password = parts[2];
                String firstName = parts[3];
                String lastName = parts[4];
                String email = parts[5];
                int age = Integer.parseInt(parts[6]);
                char gender = parts[7].charAt(0);
                String dob = parts[8];

                users.add(new User(
                        id,
                        username,
                        password,
                        firstName,
                        lastName,
                        email,
                        age,
                        gender,
                        dob
                ));
            }

        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }

        return users;
    }

    public static ArrayList<Post> loadPosts(ArrayList<User> users) {

        ArrayList<Post> posts = new ArrayList<>();

        File file = new File(POST_FILE);
        if (!file.exists()) return posts;

        try (BufferedReader reader =new BufferedReader(new FileReader(POST_FILE))) {

            String line;
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

            while ((line = reader.readLine()) != null) {

                String[] parts = line.split("\\|");

                int id = Integer.parseInt(parts[0]);
                String authorUsername = parts[1];
                String content = parts[2];
                int likes = Integer.parseInt(parts[3]);
                String formattedTime = parts[4];

                Date date = sdf.parse(formattedTime);
                long timestamp = date.getTime();

                User author = null;

                for (User u : users) {
                    if (u.getUsername().equals(authorUsername)) {
                        author = u;
                        break;
                    }
                }

                if (author != null) {
                    Post post = new Post(id, content, author, timestamp);

                
                    for (int i = 0; i < likes; i++) {
                        post.like();
                   }

                    posts.add(post);
                }
           }

        } catch (Exception e) {
            System.out.println("Error loading posts: " + e.getMessage());
        }

        return posts;
    }
}