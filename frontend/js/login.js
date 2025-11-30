// login.js

// Simulated login - replace this with your actual login verification later
document.addEventListener("DOMContentLoaded", function () {
  const loginForm = document.querySelector("form");
  if (loginForm) {
    loginForm.addEventListener("submit", function (e) {
      e.preventDefault();

      const roleInput = (document.querySelector("#role")?.value || '').trim().toLowerCase();
      const email = document.querySelector("#email").value;

      // Normalize role to app roles
      const role = (roleInput === 'employer' || roleInput === 'recruiter') ? 'recruiter' : 'student';

      // Save login state
      localStorage.setItem("isLoggedIn", "true");
      localStorage.setItem("userRole", role);
      localStorage.setItem("userEmail", email);

      // Redirect to role-based dashboard
      if (role === 'recruiter') {
        window.location.href = "recruiter-dashboard.html";
      } else {
        window.location.href = "student-dashboard.html";
      }
    });
  }

  // Hide navbar if user is not logged in
  const nav = document.getElementById("mainNav");
  const isLoggedIn = localStorage.getItem("isLoggedIn");

  if (!isLoggedIn && nav) {
    nav.style.display = "none";
  }
});