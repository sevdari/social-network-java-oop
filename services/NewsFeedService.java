package org.example.systemDesign.socialNetwork.services;

import org.example.systemDesign.socialNetwork.entities.Post;
import org.example.systemDesign.socialNetwork.entities.User;
import org.example.systemDesign.socialNetwork.interfaces.NewsFeedGenerationStrategy;
import org.example.systemDesign.socialNetwork.repositories.PostRepository;

import java.util.List;

public class NewsFeedService {
    private NewsFeedGenerationStrategy strategy;
    private final PostRepository postRepository;

    public NewsFeedService(NewsFeedGenerationStrategy strategy, PostRepository postRepository){
        this.strategy = strategy;
        this.postRepository = postRepository;
    }

    public void setStrategy(NewsFeedGenerationStrategy strategy){
        this.strategy = strategy;
    }

    public List<Post> getNewsFeed(User user){
        return strategy.generateFeed(user, postRepository.getAllPosts());
    }
}
