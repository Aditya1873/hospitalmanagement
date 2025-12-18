// js/admin/appointments.js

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

async function loadAppointments() {
  verifyAdmin();

  const tbody = document.getElementById("appointmentsTableBody");

  const res = await fetch(`${API_BASE_URL}/admin/appointments`, {
    headers: getAuthHeaders(),
  });

  const apps = await res.json();
  tbody.innerHTML = "";

  apps.forEach((a) => {
    const tr = document.createElement("tr");

    tr.innerHTML = `
      <td>${a.id}</td>
      <td>${a.patient?.user?.fullName}</td>
      <td>${a.doctor?.user?.fullName}</td>
      <td>${a.date}</td>
      <td>${a.timeSlot}</td>
      <td>${a.status}</td>
    `;

    tbody.appendChild(tr);
  });
}

window.addEventListener("DOMContentLoaded", loadAppointments);
