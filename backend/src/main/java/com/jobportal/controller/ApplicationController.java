package com.jobportal.controller;

import com.jobportal.dao.ApplicationDao;
import com.jobportal.model.Application;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@CrossOrigin(origins = "*")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private JobService jobService;

    // Change MVC view path to avoid conflict with REST controller
    @GetMapping("/applications/view/recruiter/{id}")
    public String getApplicationsForRecruiter(@PathVariable Long id, Model model) {
        model.addAttribute("applications", applicationService.getByRecruiterId(id));
        return "recruiter-applications";
    }

    @PostMapping(value = "/applications/apply/{jobId}")
    public Object applyForJob(
            @PathVariable Long jobId,
            @RequestParam Long studentId,
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) String studentDescription,
            @RequestHeader(name = "Accept", required = false) String acceptHeader
    ) {
        Map<String, Object> resp = new HashMap<>();

        if (jobService.getJobById(jobId).isEmpty()) {
            resp.put("success", false);
            resp.put("message", "Job not found");
            return ResponseEntity.status(404).body(resp);
        }

        Application existing = applicationService.getByJobIdAndStudentId(jobId, studentId);
        if (existing != null) {
            resp.put("success", false);
            resp.put("message", "Already applied to this job");
            return ResponseEntity.status(409).body(resp);
        }

        Application app = new Application();
        app.setJobId(jobId);
        app.setStudentId(studentId);
        // Set recruiterId to avoid null constraint issues
        jobService.getJobById(jobId).ifPresent(job -> app.setRecruiterId(job.getRecruiterId()));
        app.setStudentName(studentName != null ? studentName : "");
        app.setStudentDescription(studentDescription != null ? studentDescription : "");
        app.setStatus("Pending");
        applicationService.save(app);

        if (acceptHeader != null && acceptHeader.contains(MediaType.APPLICATION_JSON_VALUE)) {
            return ResponseEntity.ok(Map.of("success", true, "message", "Application submitted successfully!"));
        }

        return "redirect:/student/dashboard/" + studentId + "?success=applied";
    }
}