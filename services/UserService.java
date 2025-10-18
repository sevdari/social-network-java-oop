package org.example.systemDesign.socialNetwork.services;

import org.example.systemDesign.socialNetwork.entities.User;
import org.example.systemDesign.socialNetwork.repositories.UserRepository;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User createUser(String name){
        User user = new User(name);
        userRepository.save(user);
        return user;
    }

    public void addFriends(String userId1, String userId2){
        User user1 = userRepository.findById(userId1);
        User user2 = userRepository.findById(userId2);
        if(user1 == null || user2 == null){
            throw new RuntimeException("Add Friend: Invalid user ID!");
        }
        user1.addFriend(user2);
        user2.addFriend(user1);
    }

    public User getUserById(String userId){
        return userRepository.findById(userId);
    }

}
