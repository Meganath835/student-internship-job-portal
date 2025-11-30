const API_BASE = 'http://localhost:8080';

document.addEventListener('DOMContentLoaded', async () => {
  const user = JSON.parse(localStorage.getItem('user') || 'null');
  const dashboard = document.getElementById('dashboardContent');

  if (!user) {
    dashboard.innerHTML = '<p>Please log in first.</p>';
    return;
  }

  const role = (user.role || '').toLowerCase();
  const userId = user.id;

  if (role === 'student') {
    dashboard.innerHTML = '<h2>Available Jobs</h2><div class="job-list" id="jobList"></div>';
    try {
      const res = await fetch(`${API_BASE}/jobs`);
      const jobs = await res.json();
      const jobList = document.getElementById('jobList');
      jobs.forEach(job => {
        const card = document.createElement('div');
        card.className = 'job-card';
        card.innerHTML = `
          <h3>${job.jobTitle || job.title}</h3>
          <p>${job.jobDescription || job.description || ''}</p>
          <div>Location: ${job.location || ''}</div>
          <button class="btn" data-job-id="${job.id}">Apply</button>
        `;
        card.querySelector('button').addEventListener('click', () => applyJob(job.id, user));
        jobList.appendChild(card);
      });
    } catch (e) {
      const jobList = document.getElementById('jobList');
      jobList.innerHTML = '<p>Failed to load jobs.</p>';
    }
  } else if (role === 'employer' || role === 'recruiter') {
    dashboard.innerHTML = `
      <h2>Post a New Job</h2>
      <form id="postJobForm">
        <input type="text" name="jobTitle" placeholder="Job Title" required>
        <input type="text" name="jobDescription" placeholder="Job Description" required>
        <input type="text" name="location" placeholder="Location" required>
        <button type="submit" class="btn employer">Post Job</button>
      </form>
      <div id="postJobMessage"></div>
      <h2>Applicants</h2>
      <div id="applicationsList"></div>
    `;
    // Handle Job Posting
    const postJobForm = document.getElementById('postJobForm');
    postJobForm.addEventListener('submit', async (e) => {
      e.preventDefault();
      const data = Object.fromEntries(new FormData(postJobForm));
      const payload = {
        jobTitle: data.jobTitle,
        description: data.jobDescription,
        location: data.location,
        recruiterId: userId
      };
      try {
        const res = await fetch(`${API_BASE}/jobs`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(payload)
        });
        const msg = document.getElementById('postJobMessage');
        if (res.ok) {
          msg.textContent = 'Job posted!';
          msg.style.color = 'green';
          postJobForm.reset();
        } else {
          msg.textContent = 'Error posting job.';
          msg.style.color = 'crimson';
        }
      } catch (err) {
        alert('Network error posting job. Is backend running?');
      }
    });

    // Fetch Applicants
    try {
      const res = await fetch(`${API_BASE}/applications/recruiter/${userId}`);
      const applications = await res.json();
      const listEl = document.getElementById('applicationsList');
      applications.forEach(app => {
        const el = document.createElement('div');
        el.className = 'job-card';
        el.innerHTML = `
          <strong>Student:</strong> ${app.studentName || app.studentId}<br>
          <strong>Job:</strong> ${app.jobTitle || app.jobId}<br>
          <span>Status: ${app.status}</span>
        `;
        listEl.appendChild(el);
      });
    } catch (e) {
      const listEl = document.getElementById('applicationsList');
      listEl.innerHTML = '<p>Failed to load applications.</p>';
    }
  }
});

// Apply function for students
async function applyJob(jobId, user) {
  const userId = user.id;
  try {
    const res = await fetch(`${API_BASE}/applications/apply`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ jobId, studentId: userId, studentName: user.name || '', studentDescription: '' })
    });
    if (res.ok) {
      alert('Applied successfully!');
    } else {
      const text = await res.text();
      alert(text || 'Failed to apply.');
    }
  } catch (err) {
    alert('Network error applying to job. Is backend running?');
  }
}