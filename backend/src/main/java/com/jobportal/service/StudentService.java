package com.jobportal.service;

import com.jobportal.dao.UserDao;
import com.jobportal.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private UserDao userDao;

    public boolean registerStudent(User user) {
        Optional<User> existing = userDao.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            return false; // Email already exists
        }
        userDao.save(user);
        return true;
    }

    public User login(String email, String password) {
        Optional<User> userOpt = userDao.findByEmailAndPassword(email, password);
        return userOpt.orElse(null);
    }

    public Optional<User> getStudentById(Long id) {
        return userDao.findById(id);
    }
}
