package org.example.systemDesign.socialNetwork.services;


import org.example.systemDesign.socialNetwork.entities.Post;
import org.example.systemDesign.socialNetwork.entities.User;
import org.example.systemDesign.socialNetwork.interfaces.PostObserver;
import org.example.systemDesign.socialNetwork.repositories.PostRepository;

import java.util.ArrayList;
import java.util.List;

public class PostService {
    private final PostRepository postRepository;
    private final List<PostObserver> observers = new ArrayList<>();

    public PostService(PostRepository postRepository){
        this.postRepository = postRepository;
    }

    public void likePost(User user, String postId){
        Post post = postRepository.findById(postId);
        post.addLike(user);
        for(PostObserver observer: observers){
            observer.onLike(post, user);
        }
    }

    public Post createPost(User user, String content){
        Post post = new Post(user, content);
        postRepository.save(post);
        for(PostObserver observer: observers){
            observer.onPostCreated(post);
        }
        return post;
    }

    public void addObserver(PostObserver observer){
        observers.add(observer);
    }

}
