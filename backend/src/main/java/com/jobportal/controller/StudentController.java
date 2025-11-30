package com.jobportal.controller;

import com.jobportal.service.ApplicationService;
import com.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private JobService jobService;

    @Autowired
    private ApplicationService applicationService;

    // ✅ Student Dashboard
    @GetMapping("/dashboard/{id}")
    public String studentDashboard(@PathVariable Long id, Model model) {
        model.addAttribute("studentId", id);
        model.addAttribute("jobs", jobService.getAllJobs());
        model.addAttribute("applications", applicationService.getByStudentId(id));
        return "student-dashboard";
    }

    // ✅ Logout
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login";
    }
}
