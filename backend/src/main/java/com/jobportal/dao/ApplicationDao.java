package com.jobportal.dao;

import com.jobportal.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApplicationDao extends JpaRepository<Application, Long> {

    // ✅ Fix: match the entity field names exactly
    List<Application> findByStudentId(Long studentId);

    List<Application> findByJobId(Long jobId);
}
