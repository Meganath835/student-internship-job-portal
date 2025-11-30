package com.jobportal.repository;

import com.jobportal.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByRecruiterId(Long recruiterId);
    List<Application> findByStudentId(Long studentId);

    Optional<Application> findByJobIdAndStudentId(Long jobId, Long studentId);

    long countByRecruiterId(Long recruiterId);
    long countByRecruiterIdAndStatus(Long recruiterId, String status);

    void deleteByRecruiterId(Long recruiterId);
}
