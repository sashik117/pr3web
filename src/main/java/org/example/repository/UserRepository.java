package org.example.repository;

import org.example.model.User;
import java.util.*;

public class UserRepository {
    private final Map<Long, User> users = new HashMap<>();
    private long idCounter = 1;

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public User save(User user) {
        if (user.getId() == null) user.setId(idCounter++);
        users.put(user.getId(), user);
        return user;
    }

    public Optional<User> findByName(String name) {
        return users.values().stream()
                .filter(u -> u.getName().equalsIgnoreCase(name))
                .findFirst();
    }
}
