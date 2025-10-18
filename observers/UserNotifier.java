package org.example.systemDesign.socialNetwork.observers;

import org.example.systemDesign.socialNetwork.entities.Post;
import org.example.systemDesign.socialNetwork.entities.User;
import org.example.systemDesign.socialNetwork.interfaces.PostObserver;

public class UserNotifier implements PostObserver {
    public void onLike(Post post, User user){
        String notification = "Your post " + post.getId() + " was liked by " + user.getName();
        post.getAuthor().notify(notification);
    }

    public void onPostCreated(Post post){
        User author = post.getAuthor();
        String notification = author.getName() + " made a new post: " + post.getId();
        for(User friend: author.getFriends()){
            friend.notify(notification);
        }
    }
}
