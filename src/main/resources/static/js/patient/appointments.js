const token = localStorage.getItem("token");
const userId = localStorage.getItem("userId");

if (!token) location.href = "/auth/login.html";

document.addEventListener("DOMContentLoaded", loadAppointments);

async function loadAppointments() {
    try {
        const res = await fetch(`http://localhost:8080/api/patient/appointments/${userId}`, {
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        console.log("STATUS:", res.status);
        const data = await res.json();
        console.log("DATA:", data);

        if (!Array.isArray(data)) {
            alert("Invalid data format");
            return;
        }

        renderAppointments(data);

    } catch (err) {
        console.error("Error loading appointments:", err);
        alert("Something went wrong while loading appointments");
    }
}


function renderAppointments(appointments) {
    const tbody = document.querySelector("#appointmentsTable tbody");
    tbody.innerHTML = "";

    appointments.forEach(app => {
        const doctorName = app.doctor?.user?.fullName ?? "Unknown";
        const specialization = app.doctor?.specialization ?? "-";

        // Backend fields: appointment.date, appointment.time
        const date = app.date ?? "N/A";
        const time = app.time ?? "N/A";

        const status = app.status ?? "PENDING";

        const row = `
            <tr>
                <td>${doctorName}</td>
                <td>${specialization}</td>
                <td>${date}</td>
                <td>${time}</td>
                <td>${status}</td>
            </tr>
        `;

        tbody.innerHTML += row;
    });
}
