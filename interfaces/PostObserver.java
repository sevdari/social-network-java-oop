package org.example.systemDesign.socialNetwork.interfaces;

import org.example.systemDesign.socialNetwork.entities.Post;
import org.example.systemDesign.socialNetwork.entities.User;

public interface PostObserver {
    void onPostCreated(Post post);
    void onLike(Post post, User user);
}
