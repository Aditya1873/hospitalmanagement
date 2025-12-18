// doctor-search-medical-record.js

// Base API URL (change if needed)
const BASE_API_URL = "http://localhost:8080/api/doctor";

// Elements
const appointmentIdInput = document.getElementById("appointmentIdInput");
const searchBtn = document.getElementById("searchBtn");
const messageDiv = document.getElementById("message");
const resultTable = document.getElementById("resultTable");
const resultBody = document.getElementById("resultBody");

// Attach click event
searchBtn.addEventListener("click", searchRecord);

// Also allow Enter key on input
appointmentIdInput.addEventListener("keyup", function (e) {
    if (e.key === "Enter") {
        searchRecord();
    }
});

async function searchRecord() {
    clearMessage();
    hideTable();

    const token = localStorage.getItem("token");

    if (!token) {
        showMessage("You are not logged in. Please login first.");
        return;
    }

    const appointmentId = appointmentIdInput.value.trim();

    if (!appointmentId) {
        showMessage("Please enter an Application / Appointment ID.");
        return;
    }

    try {
        const url = `${BASE_API_URL}/medical-record/search/${appointmentId}`;
        const response = await fetch(url, {
            method: "GET",
            headers: {
                "Authorization": `Bearer ${token}`
            }
        });

        if (response.status === 400) {
            const text = await response.text();
            showMessage(text || "Invalid Appointment ID.");
            return;
        }

        if (response.status === 404) {
            const text = await response.text();
            showMessage(text || "No medical records found for this Appointment ID.");
            return;
        }

        if (!response.ok) {
            const text = await response.text();
            showMessage("Error: " + (text || response.status));
            return;
        }

        const data = await response.json();
        renderResults(data);

    } catch (err) {
        console.error("Error while searching record:", err);
        showMessage("Something went wrong. Check console for details.");
    }
}

function renderResults(data) {
    resultBody.innerHTML = "";

    // API may return single object or list. Normalise to array.
    const records = Array.isArray(data) ? data : [data];

    if (records.length === 0) {
        showMessage("No medical records found.");
        return;
    }

    records.forEach(record => {
        const tr = document.createElement("tr");

        // Adjust property names according to your MedicalRecord entity JSON
        // Example assumed structure:
        // record.id, record.appointment.id, record.doctor.user.fullName, record.patient.user.fullName

        const recordId = record.id ?? "";
        const appointmentId = record.appointment?.id ?? "";
        const doctorName = record.doctor?.user?.fullName ?? record.doctor?.name ?? "";
        const patientName = record.patient?.user?.fullName ?? record.patient?.name ?? "";
        const diagnosis = record.diagnosis ?? "";
        const treatment = record.treatment ?? "";
        const prescription = record.prescription ?? "";
        const tests = record.tests ?? "";
        const notes = record.notes ?? "";

        tr.innerHTML = `
            <td>${recordId}</td>
            <td>${appointmentId}</td>
            <td>${doctorName}</td>
            <td>${patientName}</td>
            <td>${diagnosis}</td>
            <td>${treatment}</td>
            <td>${prescription}</td>
            <td>${tests}</td>
            <td>${notes}</td>
        `;

        resultBody.appendChild(tr);
    });

    showTable();
}

function showMessage(msg) {
    messageDiv.textContent = msg;
}

function clearMessage() {
    messageDiv.textContent = "";
}

function showTable() {
    resultTable.classList.remove("hidden");
}

function hideTable() {
    resultTable.classList.add("hidden");
}
