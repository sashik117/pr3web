package org.example.service;

import org.example.model.User;
import org.example.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User findOrCreate(String name, String email) {
        Optional<User> existing = userRepository.findByName(name);
        if (existing.isPresent()) return existing.get();

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        return userRepository.save(user);
    }
}
