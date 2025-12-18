const token = localStorage.getItem("token");
const userId = localStorage.getItem("userId");

if (!token) location.href = "/auth/login.html";

async function loadBills() {
    try {
        const res = await fetch(`http://localhost:8080/api/patient/bills/${userId}`, {
            headers: { "Authorization": "Bearer " + token }
        });

        const bills = await res.json();
        const table = document.getElementById("billList");
        table.innerHTML = "";

        bills.forEach(b => {
            table.innerHTML += `
                <tr>
                    <td>${b.consultationFee}</td>
                    <td>${b.testCharges}</td>
                    <td>${b.total}</td>
                    <td>${b.status}</td>
                </tr>
            `;
        });

    } catch (err) {
        console.log(err);
        alert("Failed to load bills");
    }
}

loadBills();
