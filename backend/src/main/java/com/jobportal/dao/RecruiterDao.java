package com.jobportal.dao;

import com.jobportal.model.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecruiterDao extends JpaRepository<Recruiter, Long> {
    Recruiter findByEmail(String email);
}
