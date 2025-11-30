package com.jobportal.service;

import com.jobportal.dao.RecruiterDao;
import com.jobportal.model.Recruiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterDao recruiterDao;

    public boolean register(Recruiter recruiter) {
        if (recruiterDao.findByEmail(recruiter.getEmail()) != null) {
            return false;
        }
        recruiterDao.save(recruiter);
        return true;
    }

    public Recruiter login(String email, String password) {
        Recruiter recruiter = recruiterDao.findByEmail(email);
        if (recruiter != null && recruiter.getPassword().equals(password)) {
            return recruiter;
        }
        return null;
    }
}
