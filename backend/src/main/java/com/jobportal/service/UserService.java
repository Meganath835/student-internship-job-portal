package com.jobportal.service;

import com.jobportal.model.User;
import com.jobportal.repository.UserRepository; // ✅ Use repository not DAO
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ✅ Register user
    public boolean register(User user) {
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            return false; // email already taken
        }
        userRepository.save(user);
        return true;
    }

    // ✅ Login user
    public User login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmailAndPassword(email, password);
        return userOpt.orElse(null);
    }

    // ✅ Get user by ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }
}

