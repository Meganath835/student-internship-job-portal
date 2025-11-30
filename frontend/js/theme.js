// === Theme + Profile Dropdown Script ===

// 🌓 Apply saved theme
(function initializeTheme() {
  const savedTheme = localStorage.getItem("theme") || "dark";
  if (savedTheme === "light") document.body.classList.add("light-mode");
})();

// 🌙 Create Theme Toggle Button (floating, not in nav)
function setupThemeToggle() {
  const themeToggle = document.createElement("button");
  themeToggle.id = "themeToggle";
  themeToggle.textContent = document.body.classList.contains("light-mode") ? "☀️" : "🌙";
  themeToggle.setAttribute("aria-label", "Toggle theme");
  // Minimal floating styles to avoid nav/button styling
  themeToggle.style.position = "fixed";
  themeToggle.style.right = "16px";
  themeToggle.style.bottom = "16px";
  themeToggle.style.zIndex = "10000";
  themeToggle.style.background = "transparent";
  themeToggle.style.color = "var(--primary)";
  themeToggle.style.border = "1px solid var(--primary)";
  themeToggle.style.borderRadius = "50%";
  themeToggle.style.width = "36px";
  themeToggle.style.height = "36px";
  themeToggle.style.display = "flex";
  themeToggle.style.alignItems = "center";
  themeToggle.style.justifyContent = "center";
  themeToggle.style.cursor = "pointer";
  themeToggle.style.boxShadow = "0 2px 8px rgba(0,191,255,0.2)";

  themeToggle.addEventListener("click", () => {
    document.body.classList.toggle("light-mode");
    const isLight = document.body.classList.contains("light-mode");
    localStorage.setItem("theme", isLight ? "light" : "dark");
    themeToggle.textContent = isLight ? "☀️" : "🌙";
  });
  document.body.appendChild(themeToggle);
}

// 🚪 Logout
function logout() {
  localStorage.clear();
  alert("✅ You have been logged out.");
  window.location.href = "index.html";
}

// 🧩 Initialize on Page Load
window.addEventListener("DOMContentLoaded", () => {
  // Only create a floating theme toggle; do NOT inject into nav
  setupThemeToggle();
  // Intentionally remove profile dropdown injection from navigation
});