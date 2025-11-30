package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    // ✅ Post new job
    @PostMapping("/post")
    public String postJob(@ModelAttribute Job job) {
        job.setStatus("Open");
        jobService.saveJob(job);
        return "redirect:/recruiter/dashboard/" + job.getRecruiterId();
    }

    // ✅ List all open jobs (student view)
    @GetMapping("/open")
    public String listOpenJobs(Model model) {
        List<Job> openJobs = jobService.getOpenJobs();
        model.addAttribute("jobs", openJobs);
        return "student-dashboard";
    }

    // ✅ Job details page (optional)
    @GetMapping("/{id}")
    public String viewJob(@PathVariable Long id, Model model) {
        Job job = jobService.getJobById(id).orElse(null);
        model.addAttribute("job", job);
        return "job-details";
    }
}
