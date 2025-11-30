// API base for backend
const API_BASE = 'http://localhost:8080';

// Student Registration
document.addEventListener('DOMContentLoaded', () => {
  const studentForm = document.getElementById('studentRegisterForm');
  if (studentForm) {
    studentForm.addEventListener('submit', async (e) => {
      e.preventDefault();
      const data = Object.fromEntries(new FormData(studentForm));
      try {
        const res = await fetch(`${API_BASE}/register`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({
            name: data.fullName,
            email: data.email,
            password: data.password,
            role: 'student'
          })
        });
        const msg = document.getElementById('studentRegisterMessage');
        if (res.ok) {
          const json = await res.json().catch(() => ({ success: true }));
          msg.textContent = json.message || 'Registration successful!';
          msg.style.color = 'green';
          studentForm.reset();
        } else {
          let errorMsg = 'Registration failed';
          try {
            const errJson = await res.json();
            if (errJson && errJson.message) errorMsg = errJson.message;
          } catch (_) {
            const text = await res.text();
            if (text) errorMsg = text;
          }
          msg.textContent = errorMsg;
          msg.style.color = 'crimson';
        }
      } catch (err) {
        alert('Network error during registration. Is the backend running?');
      }
    });
  }

  // Employer Registration
  const employerForm = document.getElementById('employerRegisterForm');
  if (employerForm) {
    employerForm.addEventListener('submit', async (e) => {
      e.preventDefault();
      const data = Object.fromEntries(new FormData(employerForm));
      try {
        const res = await fetch(`${API_BASE}/register`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({
            name: data.companyName,
            email: data.email,
            password: data.password,
            role: 'employer'
          })
        });
        const msg = document.getElementById('employerRegisterMessage');
        if (res.ok) {
          const json = await res.json().catch(() => ({ success: true }));
          msg.textContent = json.message || 'Registration successful!';
          msg.style.color = 'green';
          employerForm.reset();
        } else {
          let errorMsg = 'Registration failed';
          try {
            const errJson = await res.json();
            if (errJson && errJson.message) errorMsg = errJson.message;
          } catch (_) {
            const text = await res.text();
            if (text) errorMsg = text;
          }
          msg.textContent = errorMsg;
          msg.style.color = 'crimson';
        }
      } catch (err) {
        alert('Network error during registration. Is the backend running?');
      }
    });
  }

  // Login (not used on login.html where auth.js handles it)
  const loginForm = document.getElementById('loginForm');
  if (loginForm) {
    loginForm.addEventListener('submit', async (e) => {
      e.preventDefault();
      const data = Object.fromEntries(new FormData(loginForm));
      try {
        const res = await fetch(`${API_BASE}/login`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({ email: data.email, password: data.password })
        });
        const msg = document.getElementById('loginMessage');
        if (res.ok) {
          const user = await res.json();
          localStorage.setItem('user', JSON.stringify(user));
          const role = (user.role || '').toLowerCase();
          if (role === 'recruiter') {
            window.location.href = 'recruiter-dashboard.html';
          } else {
            window.location.href = 'student-dashboard.html';
          }
        } else {
          let errorMsg = 'Login failed';
          try {
            const errJson = await res.json();
            if (errJson && errJson.message) errorMsg = errJson.message;
          } catch (_) {
            const text = await res.text();
            if (text) errorMsg = text;
          }
          msg.textContent = errorMsg;
          msg.style.color = 'crimson';
        }
      } catch (err) {
        alert('Network error during login. Is the backend running?');
      }
    });
  }
});