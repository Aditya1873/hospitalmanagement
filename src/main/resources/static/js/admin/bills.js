// js/admin/bills.js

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

async function loadBills() {
  verifyAdmin();

  const tbody = document.getElementById("billsTableBody");

  const res = await fetch(`${API_BASE_URL}/admin/bills`, {
    headers: getAuthHeaders(),
  });

  const bills = await res.json();

  tbody.innerHTML = "";

  bills.forEach((b) => {
    const tr = document.createElement("tr");

    tr.innerHTML = `
      <td>${b.id}</td>
      <td>${b.patient?.user?.fullName}</td>
      <td>${b.consultationFee}</td>
      <td>${b.testCharges}</td>
      <td>${b.status}</td>
    `;

    tbody.appendChild(tr);
  });
}

window.addEventListener("DOMContentLoaded", loadBills);
