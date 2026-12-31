const API_URL = "http://localhost:8080/api";

document.getElementById("loginForm").addEventListener("submit", async function (event) {

    event.preventDefault();

    const userId = document.getElementById("userId").value;
    const pin = document.getElementById("pin").value;
    const message = document.getElementById("message");

    try {

        const response = await fetch(`${API_URL}/auth/login`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                userId: userId,
                pin: pin
            })
        });

        const data = await response.json();

        if (response.ok) {

            message.style.color = "green";
            message.textContent = "Login successful!";

            localStorage.setItem("userId", data.userId);
            localStorage.setItem("accountHolder", data.accountHolder);
            localStorage.setItem("balance", data.balance);

            setTimeout(() => {
                window.location.href = "dashboard.html";
            }, 1000);

        } else {

            message.style.color = "red";
            message.textContent = data.message || "Invalid User ID or PIN";

        }

    } catch (error) {

        message.style.color = "red";
        message.textContent = "Unable to connect to server!";

    }

});