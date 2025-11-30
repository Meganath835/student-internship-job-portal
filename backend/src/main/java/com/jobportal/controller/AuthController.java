package com.jobportal.controller;

import com.jobportal.service.AuthService;

import jakarta.servlet.http.HttpSession;

import com.jobportal.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
public ResponseEntity<?> register(@RequestBody User user) {
    // Debug line to check what data came from frontend
    System.out.println("🟢 Incoming registration data: " + user);

    // Default role if missing
    if (user.getRole() == null || user.getRole().isEmpty()) {
        user.setRole("student");
    }

    Map<String, Object> result = authService.register(user);
    boolean success = Boolean.TRUE.equals(result.get("success"));

    if (success) {
        System.out.println("✅ Registration successful for: " + user.getEmail() + " | Role: " + user.getRole());
        return ResponseEntity.ok(result);
    } else {
        String message = (String) result.getOrDefault("message", "Registration failed");
        System.out.println("❌ Registration failed for: " + user.getEmail() + " | Reason: " + message);
        int status = "Email already registered".equals(message) ? 409 : 400;
        return ResponseEntity.status(status).body(result);
    }
}


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        User user = authService.login(body.get("email"), body.get("password"));
        if (user != null)
            return ResponseEntity.ok(user);
        else
            return ResponseEntity.status(401).body("{\"success\":false, \"message\":\"Invalid credentials\"}");
    }

    @GetMapping("/logout")
    
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}


