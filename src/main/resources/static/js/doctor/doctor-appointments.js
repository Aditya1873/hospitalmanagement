// js/doctor/appointments.js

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

async function fetchDoctorAppointments() {
  const doctorUserId = getLoggedInDoctorUserId();
  if (!doctorUserId) return;

  const messageDiv = document.getElementById("appointmentsMessage");
  const tbody = document.getElementById("appointmentsTableBody");

  messageDiv.textContent = "Loading appointments...";
  tbody.innerHTML = "";

  try {
    const res = await fetch(
      `${API_BASE_URL}/doctor/appointments/${doctorUserId}`,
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
      throw new Error(text || "Failed to load appointments");
    }

    const appointments = await res.json();

    if (!appointments || appointments.length === 0) {
      messageDiv.textContent = "No appointments found.";
      return;
    }

    messageDiv.textContent = "";

    appointments.forEach((appt) => {
      const tr = document.createElement("tr");

      tr.innerHTML = `
        <td>${appt.id}</td>
        <td>${appt.patient?.user?.fullName || "N/A"}</td>
        <td>${appt.patient?.age || "-"}</td>
        <td>${appt.date || "-"}</td>
        <td>${appt.timeSlot || "-"}</td>
        <td>${appt.status || "-"}</td>
        <td>
          <button class="btn-accept" data-id="${appt.id}">Accept</button>
          <button class="btn-reject" data-id="${appt.id}">Reject</button>
          <button class="btn-complete" data-id="${appt.id}">Complete</button>
        </td>
      `;

      tbody.appendChild(tr);
    });

    attachAppointmentActionHandlers();
  } catch (err) {
    console.error(err);
    messageDiv.textContent = "Error loading appointments.";
  }
}

function attachAppointmentActionHandlers() {
  document.querySelectorAll(".btn-accept").forEach((btn) => {
    btn.addEventListener("click", () =>
      updateAppointmentStatus(btn.dataset.id, "accept")
    );
  });

  document.querySelectorAll(".btn-reject").forEach((btn) => {
    btn.addEventListener("click", () =>
      updateAppointmentStatus(btn.dataset.id, "reject")
    );
  });

  document.querySelectorAll(".btn-complete").forEach((btn) => {
    btn.addEventListener("click", () =>
      updateAppointmentStatus(btn.dataset.id, "complete")
    );
  });
}

async function updateAppointmentStatus(appointmentId, action) {
  if (!confirm(`Are you sure you want to ${action} this appointment?`)) {
    return;
  }

  const messageDiv = document.getElementById("appointmentsMessage");

  try {
    const res = await fetch(
      `${API_BASE_URL}/doctor/appointment/${appointmentId}/${action}`,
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
      throw new Error(text || `Failed to ${action} appointment`);
    }

    messageDiv.textContent = text || `Appointment ${action}ed successfully`;
    fetchDoctorAppointments(); // refresh list
  } catch (err) {
    console.error(err);
    messageDiv.textContent = `Error: ${err.message}`;
  }
}

window.addEventListener("DOMContentLoaded", fetchDoctorAppointments);
