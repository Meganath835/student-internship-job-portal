package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500", "http://localhost:5173"})
public class JobsRestController {

    @Autowired
    private JobService jobService;

    @GetMapping("/jobs")
    public List<Job> listOpenJobs() {
        // Return only open jobs for students
        return jobService.getOpenJobs();
    }

    @GetMapping("/jobs/recruiter/{id}")
    public List<Job> listRecruiterJobs(@PathVariable Long id) {
        return jobService.getJobsByRecruiterId(id);
    }

    @PostMapping("/jobs")
    public ResponseEntity<Job> postJob(@RequestBody Job job) {
        job.setStatus("Open");
        Job saved = jobService.saveJob(job);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/jobs/{id}")
    public ResponseEntity<?> updateJob(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return jobService.getJobById(id).map(existing -> {
            if (body.containsKey("title")) existing.setJobTitle((String) body.get("title"));
            if (body.containsKey("jobTitle")) existing.setJobTitle((String) body.get("jobTitle"));
            if (body.containsKey("description")) existing.setDescription((String) body.get("description"));
            if (body.containsKey("jobDescription")) existing.setDescription((String) body.get("jobDescription"));
            if (body.containsKey("location")) existing.setLocation((String) body.get("location"));
            if (body.containsKey("status")) existing.setStatus((String) body.get("status"));
            Job saved = jobService.saveJob(existing);
            return ResponseEntity.ok(saved);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long id) {
        return jobService.getJobById(id).map(existing -> {
            jobService.deleteJob(id);
            return ResponseEntity.ok().build();
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}