package org.example.systemDesign.socialNetwork.entities;

import lombok.Getter;

import java.util.*;

public class User {
    @Getter
    private final String id = UUID.randomUUID().toString();
    @Getter
    private String name;
    @Getter
    private final Set<User> friends = new HashSet<>();
    private final List<Post> posts = new ArrayList<>();

    public User(String name){
        this.name = name;
    }

    public void addPost(Post post){
        posts.add(post);
    }

    public void addFriend(User user){
        friends.add(user);
    }
    public boolean isFriends(User user){
        return friends.contains(user);
    }

    public void notify(String notification){
        System.out.println("Notification to " + name + ": " + notification);
    }
}
