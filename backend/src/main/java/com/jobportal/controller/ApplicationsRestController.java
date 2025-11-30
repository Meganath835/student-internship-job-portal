package com.jobportal.controller;

import com.jobportal.model.Application;
import com.jobportal.model.Job;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import com.jobportal.dto.ApplyRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class ApplicationsRestController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private JobService jobService;

    @GetMapping("/applications/recruiter/{id}")
    public List<Application> getByRecruiter(@PathVariable Long id) {
        return applicationService.getByRecruiterId(id);
    }

    @GetMapping("/applications/student/{id}")
    public List<Application> getByStudent(@PathVariable Long id) {
        return applicationService.getByStudentId(id);
    }

    @PostMapping("/applications/apply")
    public ResponseEntity<?> apply(@RequestBody ApplyRequest req) {
        Long jobId = req.getJobId();
        Long studentId = req.getStudentId();
        String studentName = req.getStudentName() != null ? req.getStudentName() : "";
        String studentDescription = req.getStudentDescription() != null ? req.getStudentDescription() : "";

        Map<String, Object> resp = new HashMap<>();
        if (jobId == null || studentId == null) {
            resp.put("success", false);
            resp.put("message", "Missing jobId or studentId");
            return ResponseEntity.badRequest().body(resp);
        }

        Application existing = applicationService.getByJobIdAndStudentId(jobId, studentId);
        if (existing != null) {
            resp.put("success", false);
            resp.put("message", "Already applied to this job");
            return ResponseEntity.status(409).body(resp);
        }

        Job job = jobService.getJobById(jobId).orElse(null);
        if (job == null) {
            resp.put("success", false);
            resp.put("message", "Job not found");
            return ResponseEntity.status(404).body(resp);
        }

        Application app = new Application();
        app.setJobId(jobId);
        app.setRecruiterId(job.getRecruiterId());
        app.setStudentId(studentId);
        app.setStudentName(studentName);
        app.setStudentDescription(studentDescription);
        app.setStatus("Pending");
        Application saved = applicationService.save(app);

        resp.put("success", true);
        resp.put("message", "Application submitted successfully!");
        resp.put("application", saved);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/applications/status/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String status = body.getOrDefault("status", "");
        if (status.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "Missing status"));
        }
        applicationService.updateStatus(id, status);
        return ResponseEntity.ok(Map.of("success", true));
    }

    private Long toLong(Object o) {
        if (o == null) return null;
        if (o instanceof Number) return ((Number) o).longValue();
        try {
            return Long.parseLong(o.toString());
        } catch (Exception e) {
            return null;
        }
    }

    @DeleteMapping("/applications")
    public ResponseEntity<?> deleteAllApplications() {
        applicationService.deleteAll();
        return ResponseEntity.ok(Map.of("success", true));
    }

    @DeleteMapping("/applications/recruiter/{id}")
    public ResponseEntity<?> deleteApplicationsByRecruiter(@PathVariable Long id) {
        applicationService.deleteByRecruiterId(id);
        return ResponseEntity.ok(Map.of("success", true));
    }
}