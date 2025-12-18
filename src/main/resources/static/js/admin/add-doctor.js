// js/admin/add-doctor.js

const API_BASE_URL = "http://localhost:8080/api";

function getAuthHeaders() {
  const token = localStorage.getItem("token");
  return {
    "Content-Type": "application/json",
    "Authorization": `Bearer ${token}`,
  };
}

function verifyAdmin() {
  if (localStorage.getItem("role") !== "ROLE_ADMIN") {
    alert("Admin login required!");
    window.location.href = "/login.html";
  }
}

document.addEventListener("DOMContentLoaded", () => {
  verifyAdmin();

  const form = document.getElementById("addDoctorForm");
  const msg = document.getElementById("addDoctorMessage");

  form.addEventListener("submit", async (e) => {
    e.preventDefault();

    const payload = {
      fullName: document.getElementById("fullName").value,
      email: document.getElementById("email").value,
      password: document.getElementById("password").value,
      specialization: document.getElementById("specialization").value,
      experience: document.getElementById("experience").value,
      phone: document.getElementById("phone").value,
    };

    try {
      const res = await fetch(`${API_BASE_URL}/admin/doctor/add`, {
        method: "POST",
        headers: getAuthHeaders(),
        body: JSON.stringify(payload),
      });

      const text = await res.text();
      msg.textContent = text;

      if (res.ok) form.reset();
    } catch (err) {
      msg.textContent = "Error adding doctor";
    }
  });
});
