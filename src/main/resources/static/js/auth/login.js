const API_URL = "http://localhost:8080/api/auth/login";

document.getElementById("loginForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value.trim();

    if (!email || !password) {
        alert("Please enter email and password");
        return;
    }

    const payload = { email, password };

    try {
        const res = await fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(payload)
        });

        const data = await res.json();

        if (!res.ok) {
            alert(data.message || "Login failed");
            return;
        }

        // Save JWT Token & User Details
        localStorage.setItem("token", data.token);
        localStorage.setItem("userId", data.id);
        localStorage.setItem("role", data.role);

        alert("Login successful!");

        // 🔥 Correct routing using dashboards for each role
        switch (data.role) {
            case "ROLE_PATIENT":
                window.location.href = "/patient/dashboard.html";
                break;

            case "ROLE_DOCTOR":
                window.location.href = "/doctor/dashboard.html";
                break;

            case "ROLE_ADMIN":
                window.location.href = "/admin/dashboard.html";
                break;

            default:
                alert("Unknown role!");
                break;
        }

    } catch (err) {
        console.error("Error:", err);
        alert("Server error, please try again");
    }
});
