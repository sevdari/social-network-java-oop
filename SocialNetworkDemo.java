package org.example.systemDesign.socialNetwork;

import org.example.systemDesign.socialNetwork.entities.Post;
import org.example.systemDesign.socialNetwork.entities.User;
import org.example.systemDesign.socialNetwork.observers.UserNotifier;
import org.example.systemDesign.socialNetwork.repositories.PostRepository;
import org.example.systemDesign.socialNetwork.repositories.UserRepository;
import org.example.systemDesign.socialNetwork.services.NewsFeedService;
import org.example.systemDesign.socialNetwork.services.PostService;
import org.example.systemDesign.socialNetwork.services.UserService;
import org.example.systemDesign.socialNetwork.strategies.ChronologicalOrder;
import org.example.systemDesign.socialNetwork.strategies.PopularOrder;

import java.util.List;

public class SocialNetworkDemo {
    public static void main(String[] args) {
        // Repositories
        UserRepository userRepository = new UserRepository();
        PostRepository postRepository = new PostRepository();

        // Observers
        UserNotifier userNotifier = new UserNotifier();

        // Strategies
        ChronologicalOrder chronologicalOrder = new ChronologicalOrder();
        PopularOrder popularOrder = new PopularOrder();

        // Services
        UserService userService = new UserService(userRepository);
        PostService postService = new PostService(postRepository);
        postService.addObserver(userNotifier);
        NewsFeedService newsFeedService = new NewsFeedService(chronologicalOrder, postRepository);

        // Facade
        SocialNetworkFacade facade = new SocialNetworkFacade(userService, postService, newsFeedService);

        // Demo
        User alice = facade.createUser("Alice");
        User bob = facade.createUser("Bob");
        User charlie = facade.createUser("Charlie");
        User lonely = facade.createUser("Lonely");

        facade.addFriend(alice.getId(), bob.getId());
        facade.addFriend(alice.getId(), charlie.getId());

        // Alice receives like notifications from friends and strangers
        Post postByAlice = facade.createPost(alice.getId(), "Hello, world!");
        facade.likePost(bob.getId(), postByAlice.getId());
        facade.likePost(lonely.getId(), postByAlice.getId());

        // Nobody gets a notification when lonely makes a post
        facade.createPost(lonely.getId(), "Looking to make friends!");


        // Generating a feed for Alice
        for(int i = 0; i < 5; i++){
            facade.createPost(bob.getId(), bob.getName() + i);
            facade.createPost(charlie.getId(), charlie.getName() + i);
        }

        List<Post> aliceFeed = facade.getNewsFeed(alice.getId());
        System.out.println("Generating Alice's Feed");
        for(Post post: aliceFeed){
            System.out.println("Post: " + post.getContent());
        }

        // Test out popular order
        newsFeedService.setStrategy(popularOrder);

        Post postByAlice2 = facade.createPost(alice.getId(), "Out for a matcha today");
        facade.likePost(bob.getId(), postByAlice2.getId());
        facade.createPost(alice.getId(), "Heyoo");

        List<Post> bobFeed = facade.getNewsFeed(bob.getId());
        System.out.println("Generating Bob's Feed by popular order");
        for(Post post: bobFeed){
            System.out.println("Post: " + post.getContent() + "\nLikes: " + post.getLikes());
        }

        // End of Demo
        System.out.println("Demo completed successfully.");
    }
}
