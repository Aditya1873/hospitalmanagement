const token = localStorage.getItem("token");
const userId = localStorage.getItem("userId");

if (!token) location.href = "/auth/login.html";

async function loadRecords() {
    try {
        const res = await fetch(`http://localhost:8080/api/patient/medical-records/${userId}`, {
            headers: { "Authorization": "Bearer " + token }
        });

        const records = await res.json();
        const list = document.getElementById("recordsList");
        list.innerHTML = "";

        records.forEach(r => {
            list.innerHTML += `
                <tr>
                    <td>${r.doctor.user.fullName}</td>
                    <td>${r.diagnosis}</td>
                    <td>${r.prescription}</td>
                    <td>${r.tests}</td>
                </tr>
            `;
        });

    } catch (err) {
        console.log(err);
        alert("Failed to load medical records");
    }
}

loadRecords();
