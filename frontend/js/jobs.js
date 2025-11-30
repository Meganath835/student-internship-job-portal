const API_BASE = 'http://localhost:8080';

async function fetchJobs() {
  const container = document.getElementById('jobsContainer');
  const msg = document.getElementById('jobsMessage');
  try {
    const res = await fetch(`${API_BASE}/jobs`);
    if (!res.ok) throw new Error(await res.text());
    const jobs = await res.json();
    container.innerHTML = '';
    const user = JSON.parse(localStorage.getItem('user') || 'null');
    jobs.forEach(job => {
      const card = document.createElement('div');
      card.className = 'job-card';
      card.innerHTML = `
        <h3>${job.title}</h3>
        <p><strong>Company:</strong> ${job.company}</p>
        <p><strong>Location:</strong> ${job.location}</p>
        <p>${job.description}</p>
        ${job.salary ? `<p><strong>Salary:</strong> ${job.salary}</p>` : ''}
      `;
      if (user && user.role === 'employer') {
        const actions = document.createElement('div');
        const delBtn = document.createElement('button');
        delBtn.textContent = 'Delete';
        delBtn.className = 'btn';
        delBtn.style.marginRight = '0.5rem';
        delBtn.addEventListener('click', () => deleteJob(job.id));
        const editBtn = document.createElement('button');
        editBtn.textContent = 'Edit';
        editBtn.className = 'btn';
        editBtn.addEventListener('click', () => editJob(job));
        actions.appendChild(editBtn);
        actions.appendChild(delBtn);
        card.appendChild(actions);
      }
      container.appendChild(card);
    });
    if (!jobs.length) msg.textContent = 'No jobs found.';
    else msg.textContent = '';
  } catch (err) {
    msg.textContent = `Failed to load jobs: ${err.message}`;
    msg.style.color = 'crimson';
  }
}

async function deleteJob(id) {
  if (!confirm('Are you sure you want to delete this job?')) return;
  try {
    const res = await fetch(`${API_BASE}/jobs/${id}`, { method: 'DELETE' });
    if (res.ok) {
      alert('Job deleted');
      fetchJobs();
    } else {
      alert('Delete failed');
    }
  } catch (err) {
    alert('Network error during delete.');
  }
}

async function editJob(job) {
  const title = prompt('Title', job.title);
  if (title === null) return;
  const description = prompt('Description', job.description);
  if (description === null) return;
  const company = prompt('Company', job.company);
  if (company === null) return;
  const location = prompt('Location', job.location);
  if (location === null) return;
  const salary = prompt('Salary', job.salary || '');
  if (salary === null) return;

  try {
    const res = await fetch(`${API_BASE}/jobs/${job.id}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ title, description, company, location, salary })
    });
    if (res.ok) {
      alert('Job updated');
      fetchJobs();
    } else {
      alert('Update failed');
    }
  } catch (err) {
    alert('Network error during update.');
  }
}

// Add Job form handling
function initAddJobForm() {
  const form = document.getElementById('addJobForm');
  const msg = document.getElementById('addJobMessage');
  if (!form) return;
  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    const user = JSON.parse(localStorage.getItem('user') || 'null');
    if (!user || user.role !== 'employer') {
      alert('Only logged-in employers can add jobs.');
      return;
    }
    const data = Object.fromEntries(new FormData(form));
    try {
      const res = await fetch(`${API_BASE}/jobs`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          title: data.title,
          description: data.description,
          company: data.company,
          location: data.location,
          salary: Number(data.salary) || 0,
          posted_by: user.id
        })
      });
      if (res.ok) {
        msg.textContent = 'Job added successfully!';
        msg.style.color = 'green';
        form.reset();
      } else {
        msg.textContent = 'Failed to add job';
        msg.style.color = 'crimson';
      }
    } catch (err) {
      alert('Network error while adding job.');
    }
  });
}

document.addEventListener('DOMContentLoaded', () => {
  if (document.getElementById('jobsContainer')) fetchJobs();
  initAddJobForm();
});