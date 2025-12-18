// js/admin/doctors.js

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

async function loadDoctors() {
  verifyAdmin();

  const tbody = document.getElementById("doctorsTableBody");

  const res = await fetch(`${API_BASE_URL}/admin/doctors`, {
    headers: getAuthHeaders(),
  });

  const doctors = await res.json();

  tbody.innerHTML = "";

  doctors.forEach((d) => {
    const tr = document.createElement("tr");

    tr.innerHTML = `
      <td>${d.id}</td>
      <td>${d.user?.fullName}</td>
      <td>${d.specialization}</td>
      <td>${d.experience}</td>
      <td>${d.phone}</td>
      <td>${d.available ? "Available" : "Not Available"}</td>
    `;

    tbody.appendChild(tr);
  });
}

window.addEventListener("DOMContentLoaded", loadDoctors);
