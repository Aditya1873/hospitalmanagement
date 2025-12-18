// js/doctor/profile.js

const API_BASE_URL = "http://localhost:8080/api";

function getAuthHeaders() {
  const token = localStorage.getItem("token");
  return {
    "Content-Type": "application/json",
    "Authorization": `Bearer ${token}`,
  };
}

function getLoggedInDoctorUserId() {
  const role = localStorage.getItem("role");
  const userId = localStorage.getItem("userId");

  if (!userId || role !== "ROLE_DOCTOR") {
    alert("You must be logged in as a Doctor.");
    window.location.href = "/login.html";
    return null;
  }

  return userId;
}

async function loadDoctorProfile() {
  const doctorUserId = getLoggedInDoctorUserId();
  if (!doctorUserId) return;

  const msgDiv = document.getElementById("profileMessage");

  try {
    const res = await fetch(
      `${API_BASE_URL}/doctor/profile/${doctorUserId}`,
      {
        method: "GET",
        headers: getAuthHeaders(),
      }
    );

    if (res.status === 401) {
      alert("Session expired. Please login again.");
      window.location.href = "/login.html";
      return;
    }

    if (!res.ok) {
      const text = await res.text();
      throw new Error(text || "Failed to load profile");
    }

    const doctor = await res.json();

    document.getElementById("doctorName").textContent =
      doctor.user?.fullName || "N/A";
    document.getElementById("doctorEmail").textContent =
      doctor.user?.email || "N/A";
    document.getElementById("doctorSpecialization").textContent =
      doctor.specialization || "N/A";
    document.getElementById("doctorExperience").textContent =
      doctor.experience != null ? doctor.experience + " years" : "-";
    document.getElementById("doctorPhone").textContent =
      doctor.phone || "N/A";
    document.getElementById("doctorAvailability").textContent =
      doctor.available ? "Available" : "Not Available";

    msgDiv.textContent = "";
  } catch (err) {
    console.error(err);
    msgDiv.textContent = "Error loading profile.";
  }
}

async function toggleAvailability() {
  const doctorUserId = getLoggedInDoctorUserId();
  if (!doctorUserId) return;

  const msgDiv = document.getElementById("profileMessage");
  msgDiv.textContent = "Updating availability...";

  try {
    const res = await fetch(
      `${API_BASE_URL}/doctor/profile/${doctorUserId}`,
      {
        method: "PUT",
        headers: getAuthHeaders(),
      }
    );

    if (res.status === 401) {
      alert("Session expired. Please login again.");
      window.location.href = "/login.html";
      return;
    }

    const text = await res.text();

    if (!res.ok) {
      throw new Error(text || "Failed to update availability");
    }

    msgDiv.textContent = text || "Availability updated.";
    await loadDoctorProfile(); // refresh profile
  } catch (err) {
    console.error(err);
    msgDiv.textContent = `Error: ${err.message}`;
  }
}

window.addEventListener("DOMContentLoaded", () => {
  loadDoctorProfile();

  const btn = document.getElementById("toggleAvailabilityBtn");
  if (btn) {
    btn.addEventListener("click", toggleAvailability);
  }
});
