package com.jobportal.repository;

import com.jobportal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    // ✅ All jobs posted by a recruiter
    List<Job> findByRecruiterId(Long recruiterId);

    // ✅ All jobs currently open (used by student dashboard)
    List<Job> findByStatus(String status);

    // ✅ Filtered queries: only jobs with non-null, non-empty titles
    List<Job> findByStatusAndJobTitleIsNotNullAndJobTitleNot(String status, String empty);
    List<Job> findByRecruiterIdAndJobTitleIsNotNullAndJobTitleNot(Long recruiterId, String empty);

    // ✅ For analytics
    long countByRecruiterId(Long recruiterId);
    long countByRecruiterIdAndStatus(Long recruiterId, String status);
}
