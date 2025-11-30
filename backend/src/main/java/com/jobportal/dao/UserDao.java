package com.jobportal.dao;

import com.jobportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserDao extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    // ✅ make sure this matches your column names exactly
    Optional<User> findByEmailAndPassword(String email, String password);
}
