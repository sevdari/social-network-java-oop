package org.example.systemDesign.socialNetwork.repositories;


import org.example.systemDesign.socialNetwork.entities.Post;

import java.util.*;

public class PostRepository {
    private final Map<String, Post> posts = new HashMap<>();

    public Post findById(String postId){
        return posts.get(postId);
    }

    public void save(Post post){
        posts.put(post.getId(), post);
    }

    public List<Post> getAllPosts(){
        return new ArrayList<>(posts.values());
    }

}
