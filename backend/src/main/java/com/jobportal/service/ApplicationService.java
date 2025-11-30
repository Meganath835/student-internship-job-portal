package com.jobportal.service;

import com.jobportal.model.Application;
import com.jobportal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    // ✅ Save application
    public Application save(Application application) {
        return applicationRepository.save(application);
    }

    // ✅ Get all applications
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    // ✅ Check if a student already applied for a specific job
    public Application getByJobIdAndStudentId(Long jobId, Long studentId) {
        Optional<Application> optionalApp = applicationRepository.findByJobIdAndStudentId(jobId, studentId);
        return optionalApp.orElse(null);
    }

    // ✅ Get applications by student
    public List<Application> getByStudentId(Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    // ✅ Get applications by recruiter
    public List<Application> getByRecruiterId(Long recruiterId) {
        return applicationRepository.findByRecruiterId(recruiterId);
    }

    // ✅ Update application status
    public void updateStatus(Long applicationId, String status) {
        Optional<Application> appOpt = applicationRepository.findById(applicationId);
        if (appOpt.isPresent()) {
            Application app = appOpt.get();
            app.setStatus(status);
            applicationRepository.save(app);
        }
    }

    // ✅ Delete all applications
    public void deleteAll() {
        applicationRepository.deleteAll();
    }

    // ✅ Delete applications by recruiter
    public void deleteByRecruiterId(Long recruiterId) {
        applicationRepository.deleteByRecruiterId(recruiterId);
    }
}