// js/admin/patients.js

const API_BASE_URL = "http://localhost:8080/api";

function getAuthHeaders() {
  const token = localStorage.getItem("token");
  return {
    "Authorization": `Bearer ${token}`,
  };
}

function verifyAdmin() {
  if (localStorage.getItem("role") !== "ROLE_ADMIN") {
    alert("Admin login required!");
    window.location.href = "/login.html";
  }
}

async function loadPatients() {
  verifyAdmin();

  const tbody = document.getElementById("patientsTableBody");

  const res = await fetch(`${API_BASE_URL}/admin/patients`, {
    headers: getAuthHeaders(),
  });

  const patients = await res.json();

  tbody.innerHTML = "";

  patients.forEach((p) => {
    const tr = document.createElement("tr");

    tr.innerHTML = `
      <td>${p.id}</td>
      <td>${p.user?.fullName}</td>
      <td>${p.gender}</td>
      <td>${p.age}</td>
      <td>${p.phone}</td>
      <td>${p.address}</td>
    `;
    tbody.appendChild(tr);
  });
}

window.addEventListener("DOMContentLoaded", loadPatients);
