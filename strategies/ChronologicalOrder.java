package org.example.systemDesign.socialNetwork.strategies;

import org.example.systemDesign.socialNetwork.entities.Post;
import org.example.systemDesign.socialNetwork.entities.User;
import org.example.systemDesign.socialNetwork.interfaces.NewsFeedGenerationStrategy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ChronologicalOrder implements NewsFeedGenerationStrategy {
    @Override
    public List<Post> generateFeed(User user, List<Post> posts) {
        posts = posts.stream()
                .filter(post -> user.isFriends(post.getAuthor()))
                .collect(Collectors.toList());

        posts.sort(Comparator.comparing(Post::getCreationTime));
        return posts;
    }
}
