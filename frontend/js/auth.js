const API_BASE = 'http://localhost:8080';

document.addEventListener('DOMContentLoaded', () => {
  // Register
  const registerForm = document.getElementById('registerForm');
  if (registerForm) {
    registerForm.addEventListener('submit', async (e) => {
      e.preventDefault();
      const data = Object.fromEntries(new FormData(registerForm));
      try {
        const res = await fetch(`${API_BASE}/register`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(data)
        });
        const msg = document.getElementById('registerMessage');
        if (res.ok) {
          const json = await res.json().catch(() => ({ success: true }));
          msg.textContent = json.message || 'Registration successful! You can now log in.';
          msg.style.color = 'green';
          registerForm.reset();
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

  // Login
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