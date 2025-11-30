package com.jobportal.dao;

import com.jobportal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobDao extends JpaRepository<Job, Long> {

    // ✅ Updated: use recruiterId (matches your Job.java entity field)
    List<Job> findByRecruiterId(Long recruiterId);

    // ✅ Optional: to fetch jobs by status
    List<Job> findByStatus(String status);
}
