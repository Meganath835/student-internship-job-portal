package com.jobportal.controller;

import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/recruiter")
public class RecruiterController {

    @Autowired
    private JobService jobService;

    @Autowired
    private ApplicationService applicationService;

    // ✅ Dashboard page
    @GetMapping("/dashboard/{id}")
    public String recruiterDashboard(@PathVariable Long id, Model model) {
        model.addAttribute("recruiterId", id);
        model.addAttribute("jobs", jobService.getJobsByRecruiterId(id));
        return "recruiter-dashboard";
    }

    // ✅ Applications page
    @GetMapping("/applications/{id}")
    public String recruiterApplications(@PathVariable Long id, Model model) {
        model.addAttribute("recruiterId", id);
        model.addAttribute("applications", applicationService.getByRecruiterId(id));
        return "recruiter-applications";
    }

    // ✅ Analytics page
    @GetMapping("/analytics/{id}")
    public String recruiterAnalytics(@PathVariable Long id, Model model) {
        model.addAttribute("recruiterId", id);
        model.addAttribute("totalJobs", jobService.getJobsByRecruiterId(id).size());
        model.addAttribute("applications", applicationService.getByRecruiterId(id));
        model.addAttribute("acceptedCount", applicationService.getByRecruiterId(id)
                .stream().filter(a -> "Accepted".equals(a.getStatus())).count());
        model.addAttribute("rejectedCount", applicationService.getByRecruiterId(id)
                .stream().filter(a -> "Rejected".equals(a.getStatus())).count());
        return "recruiter-analytics";
    }

    // ✅ Logout
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login";
    }
}
