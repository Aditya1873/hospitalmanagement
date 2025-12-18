// doctor-medical-record.js

// -------------------------------
// 1. Load logged-in doctor token
// -------------------------------
const token = localStorage.getItem("token");
if (!token) {
    alert("You are not logged in!");
    window.location.href = "/login.html";
}

// -------------------------------------------
// 2. FUNCTION: Submit Medical Record to API
// -------------------------------------------
async function addMedicalRecord() {

    // Read all form input values
    const appointmentId = document.getElementById("appointmentId").value;
    const diagnosis = document.getElementById("diagnosis").value;
    const treatment = document.getElementById("treatment").value;
    const prescription = document.getElementById("prescription").value;
    const tests = document.getElementById("tests").value;
    const notes = document.getElementById("notes").value;

    // -------------------------------
    // Validation: appointmentId required
    // -------------------------------
    if (!appointmentId || appointmentId.trim() === "") {
        alert("Appointment ID is required!");
        return;
    }

    // Build request body
    const body = {
        appointmentId: Number(appointmentId),
        diagnosis,
        treatment,
        prescription,
        tests,
        notes
    };

    console.log("Sending body:", body); // DEBUG

    try {
        const response = await fetch("http://localhost:8080/api/doctor/medical-record", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                "Authorization": `Bearer ${token}`
            },
            body: JSON.stringify(body)
        });

        if (response.ok) {
            const text = await response.text();
            alert("Medical Record Added Successfully!");
            console.log(text);
        } else {
            const errorText = await response.text();
            alert("Error: " + errorText);
            console.error("Error:", errorText);
        }
    } catch (err) {
        console.error("Unexpected Error:", err);
        alert("Something went wrong while adding record!");
    }
}
