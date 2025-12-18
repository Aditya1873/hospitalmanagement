// /js/patient/doctors.js

document.addEventListener("DOMContentLoaded", loadDoctors);

async function loadDoctors() {

    const token = localStorage.getItem("token");

    if (!token) {
        alert("You must log in first!");
        window.location.href = "/login.html";
        return;
    }

    try {
        const response = await fetch("http://localhost:8080/api/patient/doctors", {
            method: "GET",
            headers: {
                "Authorization": `Bearer ${token}`
            }
        });

        if (!response.ok) {
            console.error("Error fetching doctors:", response.status);
            alert("Failed to load doctors list!");
            return;
        }

        const doctors = await response.json();
        console.log("Doctors loaded:", doctors);

        const tbody = document.querySelector("#doctorTable tbody");
        tbody.innerHTML = "";

        doctors.forEach(doc => {
            const tr = document.createElement("tr");

            tr.innerHTML = `
                <td>${doc.user?.fullName ?? "Unknown"}</td>
                <td>${doc.specialization ?? "-"}</td>
                <td>${doc.experience ?? "0"} years</td>
                <td>${doc.phone ?? "-"}</td>
            `;

            tbody.appendChild(tr);
        });

    } catch (error) {
        console.error("Error:", error);
    }
}
