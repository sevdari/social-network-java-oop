package org.example.systemDesign.socialNetwork.entities;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;


public class Post {
    @Getter
    private final String id = UUID.randomUUID().toString();
    @Getter
    private final LocalDateTime creationTime = LocalDateTime.now();
    @Getter
    private final User author;
    @Getter
    private String content;
    private final Set<User> likes = new HashSet<>();


    public Post(User author, String content){
        this.author = author;
        this.content = content;
    }

    public void addLike(User user){
        likes.add(user);
    }

    public int getLikes(){
        return likes.size();
    }
}
