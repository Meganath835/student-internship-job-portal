package com.jobportal.service;

import com.jobportal.model.Job;
import com.jobportal.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    // ✅ Save or update a job
    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    // ✅ Get all jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // ✅ Get all jobs for a specific recruiter
    public List<Job> getJobsByRecruiter(Long recruiterId) {
        // Only jobs with valid, non-empty titles
        return jobRepository.findByRecruiterIdAndJobTitleIsNotNullAndJobTitleNot(recruiterId, "");
    }

    // ✅ Alias used by controllers expecting getJobsByRecruiterId
    public List<Job> getJobsByRecruiterId(Long recruiterId) {
        return getJobsByRecruiter(recruiterId);
    }

    // ✅ Get all open jobs (for students)
    public List<Job> getOpenJobs() {
        // Only jobs with valid, non-empty titles
        return jobRepository.findByStatusAndJobTitleIsNotNullAndJobTitleNot("Open", "");
    }

    // ✅ Get a job by its ID
    public Optional<Job> getJobById(Long jobId) {
        return jobRepository.findById(jobId);
    }

    // ✅ Delete a job
    public void deleteJob(Long jobId) {
        jobRepository.deleteById(jobId);
    }
}