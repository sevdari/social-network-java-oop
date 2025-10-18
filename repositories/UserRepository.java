package org.example.systemDesign.socialNetwork.repositories;

import org.example.systemDesign.socialNetwork.entities.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    private final Map<String, User> users = new HashMap<>();

    public User findById(String userId){
        return users.get(userId);
    }

    public void save(User user){
        users.put(user.getId(), user);
    }
}
