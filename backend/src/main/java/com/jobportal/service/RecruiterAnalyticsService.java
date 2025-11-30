package com.jobportal.service;

import com.jobportal.repository.JobRepository;
import com.jobportal.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecruiterAnalyticsService {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    public long totalJobs(Long recruiterId) {
        return jobRepository.countByRecruiterId(recruiterId);
    }

    public long totalApplications(Long recruiterId) {
        return applicationRepository.countByRecruiterId(recruiterId);
    }

    public long acceptedApplications(Long recruiterId) {
        return applicationRepository.countByRecruiterIdAndStatus(recruiterId, "Accepted");
    }

    public long rejectedApplications(Long recruiterId) {
        return applicationRepository.countByRecruiterIdAndStatus(recruiterId, "Rejected");
    }

    public long pendingApplications(Long recruiterId) {
        return applicationRepository.countByRecruiterIdAndStatus(recruiterId, "Pending");
    }
}
