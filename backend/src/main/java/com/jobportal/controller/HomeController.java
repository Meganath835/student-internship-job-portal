package com.jobportal.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> resp = new HashMap<>();
        resp.put("message", "Job Portal API is running");
        resp.put("endpoints", new String[]{"POST /register", "POST /login", "GET /jobs", "POST /jobs", "PUT /jobs/{id}", "DELETE /jobs/{id}"});
        return resp;
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> resp = new HashMap<>();
        resp.put("ok", true);
        resp.put("service", "job-portal-backend");
        return resp;
    }
}
