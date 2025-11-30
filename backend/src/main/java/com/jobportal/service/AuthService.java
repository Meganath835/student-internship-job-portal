package com.jobportal.service;

import com.jobportal.dao.UserDao;
import com.jobportal.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserDao userDao;

    // ✅ Register
    public Map<String, Object> register(User user) {
        Map<String, Object> result = new HashMap<>();

        // findByEmail returns Optional<User> → unwrap it
        Optional<User> existing = userDao.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            result.put("success", false);
            result.put("message", "Email already registered");
            return result;
        }

        // Default role if missing
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("student");
        }

        userDao.save(user);
        result.put("success", true);
        result.put("message", "Registration successful");
        return result;
    }

    // ✅ Login
    public User login(String email, String password) {
        // findByEmail returns Optional<User> → unwrap safely
        Optional<User> userOpt = userDao.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
}
