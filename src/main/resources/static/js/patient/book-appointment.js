const API_URL = "http://localhost:8080/api/patient/appointment/book";

// Fetch token & userId
const token = localStorage.getItem("token");
const userId = localStorage.getItem("userId");

if (!token || !userId) {
    alert("Please login first");
    window.location.href = "/auth/login.html";
}

document.getElementById("bookForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const doctorId = document.getElementById("doctorId").value;
    const date = document.getElementById("date").value;
    const timeSlot = document.getElementById("timeSlot").value;

    const payload = { doctorId, date, timeSlot };

    const res = await fetch(`${API_URL}/${userId}`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token  // FIXED
        },
        body: JSON.stringify(payload)
    });

    const text = await res.text();  // backend sends plain text, not JSON

    if (!res.ok) {
        alert("Error: " + text);
        return;
    }

    alert(text); // "Appointment booked successfully"
});
