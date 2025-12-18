const userId = localStorage.getItem("userId");
const token = localStorage.getItem("token");

if (!token) {
    window.location.href = "/auth/login.html";
}

// Load profile
async function loadProfile() {
    try {
        const res = await fetch(`http://localhost:8080/api/patient/profile/${userId}`, {
            headers: { "Authorization": "Bearer " + token }
        });

        if (!res.ok) {
            alert("Failed to load profile");
            return;
        }

        const data = await res.json();

        document.getElementById("fullName").value = data.user.fullName;
        document.getElementById("age").value = data.age || "";
        document.getElementById("gender").value = data.gender || "";
        document.getElementById("bloodGroup").value = data.bloodGroup || "";
        document.getElementById("address").value = data.address || "";
        document.getElementById("phone").value = data.phone || "";

    } catch (err) {
        console.log(err);
    }
}

// Update profile
document.getElementById("profileForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const updated = {
        age: document.getElementById("age").value,
        gender: document.getElementById("gender").value,
        bloodGroup: document.getElementById("bloodGroup").value,
        address: document.getElementById("address").value,
        phone: document.getElementById("phone").value
    };

    try {
        const res = await fetch(`http://localhost:8080/api/patient/profile/${userId}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                "Authorization": "Bearer " + token
            },
            body: JSON.stringify(updated)
        });

        const msg = await res.text();
        alert(msg);

    } catch (err) {
        console.log(err);
        alert("Update failed");
    }
});

loadProfile();
