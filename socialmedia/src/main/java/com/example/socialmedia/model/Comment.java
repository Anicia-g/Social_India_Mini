package com.example.socialmedia.model;

import jakarta.persistence.*;

@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;

    @ManyToOne
    private User user;

    public Comment() {}

    public Comment(String text, User user) {
        this.text = text;
        this.user = user;
    }

    public Long getId() { return id; }
    public String getText() { return text; }
    public User getUser() { return user; }
}
