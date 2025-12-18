// js/admin/dashboard.js

const API_BASE_URL = "http://localhost:8080/api";

function getAuthHeaders() {
  return {
    "Authorization": `Bearer ${localStorage.getItem("token")}`,
  };
}

function verifyAdmin() {
  if (localStorage.getItem("role") !== "ROLE_ADMIN") {
    alert("Admin login required!");
    window.location.href = "/login.html";
  }
}

async function loadDashboardStats() {
  verifyAdmin();

  const res = await fetch(`${API_BASE_URL}/admin/dashboard`, {
    headers: getAuthHeaders(),
  });

  const stats = await res.json();

  document.getElementById("totalPatients").textContent = stats.totalPatients;
  document.getElementById("totalDoctors").textContent = stats.totalDoctors;
  document.getElementById("totalAppointments").textContent = stats.totalAppointments;
  document.getElementById("totalBills").textContent = stats.totalBills;
  document.getElementById("totalRevenue").textContent = stats.totalRevenue;
}

window.addEventListener("DOMContentLoaded", loadDashboardStats);
