package org.example.systemDesign.socialNetwork;

import org.example.systemDesign.socialNetwork.entities.Post;
import org.example.systemDesign.socialNetwork.entities.User;
import org.example.systemDesign.socialNetwork.services.NewsFeedService;
import org.example.systemDesign.socialNetwork.services.PostService;
import org.example.systemDesign.socialNetwork.services.UserService;

import java.util.List;

public class SocialNetworkFacade {
    private final UserService userService;
    private final PostService postService;
    private final NewsFeedService newsFeedService;

    public SocialNetworkFacade(UserService userService, PostService postService, NewsFeedService newsFeedService){
        this.userService = userService;
        this.postService = postService;
        this.newsFeedService = newsFeedService;
    }

    public User createUser(String name){
        return userService.createUser(name);
    }

    public void addFriend(String userId1, String userId2){
        userService.addFriends(userId1, userId2);
    }

    public Post createPost(String userId, String content){
        User user = userService.getUserById(userId);
        return  postService.createPost(user, content);
    }

    public void likePost(String userId, String postId){
        User user = userService.getUserById(userId);
        postService.likePost(user, postId);
    }

    public List<Post> getNewsFeed(String userId){
        User user = userService.getUserById(userId);
        return newsFeedService.getNewsFeed(user);
    }
}
