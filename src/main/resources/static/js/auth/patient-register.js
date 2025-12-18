const API_URL = "http://localhost:8080/api/auth/register";

document.getElementById("patientRegisterForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const fullName = document.getElementById("fullName").value.trim();
    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value.trim();

    if (!fullName || !email || !password) {
        alert("All fields are required");
        return;
    }

    const payload = { fullName, email, password };

    try {
        const res = await fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        const data = await res.json();

        if (!res.ok) {
            alert(data.message || "Registration failed");
            return;
        }

        alert("Patient registered successfully!");
        window.location.href = "/auth/login.html";

    } catch (err) {
        console.error("Error:", err);
        alert("Server error");
    }
});
