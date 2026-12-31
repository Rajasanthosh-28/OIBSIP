const API_URL = "http://localhost:8080/api";

const userId = localStorage.getItem("userId");

if (!userId) {
    window.location.href = "index.html";
}

let currentTransaction = "";
let transactionModal;


document.addEventListener("DOMContentLoaded", () => {

    transactionModal = new bootstrap.Modal(
        document.getElementById("transactionModal")
    );

    const holder = localStorage.getItem("accountHolder") || "User";

    document.getElementById("accountHolder").textContent = holder;
    document.getElementById("welcomeName").textContent = holder;
    document.getElementById("accountId").textContent = userId;

    loadBalance();
    loadTransactions();

    document.getElementById("transactionForm")
        .addEventListener("submit", handleTransaction);

});


function openTransaction(type) {

    currentTransaction = type;

    const titles = {
        deposit: "Deposit Money",
        withdraw: "Withdraw Money",
        transfer: "Transfer Money"
    };

    document.getElementById("modalTitle").textContent = titles[type];

    document.getElementById("transactionForm").reset();

    document.getElementById("receiverField")
        .classList.toggle("d-none", type !== "transfer");

    document.getElementById("submitTransaction").textContent =
        type === "deposit" ? "Confirm Deposit" :
            type === "withdraw" ? "Confirm Withdrawal" :
                "Confirm Transfer";

    transactionModal.show();
}


function deposit() {
    openTransaction("deposit");
}


function withdraw() {
    openTransaction("withdraw");
}


function transfer() {
    openTransaction("transfer");
}


async function handleTransaction(event) {

    event.preventDefault();

    const amount = Number(
        document.getElementById("transactionAmount").value
    );

    const receiverId = document.getElementById("receiverId").value.trim();

    if (!Number.isFinite(amount) || amount <= 0) {
        alert("Please enter a valid amount.");
        return;
    }

    if (currentTransaction === "transfer" &&
        (!receiverId || receiverId === userId)) {
        alert("Please enter a different receiver User ID.");
        return;
    }

    const button = document.getElementById("submitTransaction");

    button.disabled = true;
    button.textContent = "Processing...";

    try {

        let endpoint;
        let body = { amount };

        if (currentTransaction === "transfer") {

            endpoint = `${API_URL}/accounts/${userId}/transfer`;

            body.receiverId = receiverId;

        } else {

            endpoint =
                `${API_URL}/accounts/${userId}/${currentTransaction}`;

        }

        const response = await fetch(endpoint, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(body)
        });

        const data = await response.json();

        if (!response.ok) {
            showMessage(data.message || "Transaction failed.", "danger");
            return;
        }

        transactionModal.hide();

        showMessage(
            data.message || "Transaction completed successfully!",
            "success"
        );

        await loadBalance();
        await loadTransactions();

    } catch (error) {

        showMessage("Unable to connect to banking server.", "danger");

    } finally {

        button.disabled = false;

        button.textContent =
            currentTransaction === "deposit" ? "Confirm Deposit" :
                currentTransaction === "withdraw" ? "Confirm Withdrawal" :
                    "Confirm Transfer";
    }
}


async function loadBalance() {

    try {

        const response = await fetch(
            `${API_URL}/accounts/${userId}`
        );

        if (!response.ok) {
            throw new Error("Account loading failed");
        }

        const account = await response.json();

        document.getElementById("balance").textContent =
            Number(account.balance).toLocaleString("en-IN", {
                minimumFractionDigits: 2,
                maximumFractionDigits: 2
            });

        localStorage.setItem("balance", account.balance);

    } catch (error) {

        showMessage("Unable to load account balance.", "danger");

    }
}


async function loadTransactions() {

    const table = document.getElementById("transactionList");

    try {

        const response = await fetch(
            `${API_URL}/transactions/${userId}`
        );

        if (!response.ok) {
            throw new Error("History loading failed");
        }

        const transactions = await response.json();

        table.innerHTML = "";

        if (!Array.isArray(transactions) || transactions.length === 0) {

            table.innerHTML = `
                <tr>
                    <td colspan="4" class="text-center">
                        No transactions available.
                    </td>
                </tr>
            `;

            return;
        }

        transactions.forEach(transaction => {

            const row = document.createElement("tr");

            const date = transaction.transactionDate
                ? new Date(transaction.transactionDate).toLocaleString()
                : "N/A";

            const type = transaction.type || "Transaction";

            const amount = Number(transaction.amount || 0);

            const description = transaction.description || "-";

            const typeCell = document.createElement("td");
            typeCell.textContent = type;

            const descriptionCell = document.createElement("td");
            descriptionCell.textContent = description;

            const amountCell = document.createElement("td");
            amountCell.textContent = "₹" + amount.toFixed(2);

            const dateCell = document.createElement("td");
            dateCell.textContent = date;

            row.append(typeCell, descriptionCell, amountCell, dateCell);

            table.appendChild(row);

        });

    } catch (error) {

        table.innerHTML = `
            <tr>
                <td colspan="4" class="text-center text-danger">
                    Unable to load transactions.
                </td>
            </tr>
        `;

    }
}


function showMessage(message, type) {

    const element = document.getElementById("message");

    element.className = `alert alert-${type}`;

    element.textContent = message;

    element.style.display = "block";

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });

    setTimeout(() => {
        element.style.display = "none";
    }, 4000);

}


function viewHistory() {

    document.getElementById("transactions")
        .scrollIntoView({
            behavior: "smooth"
        });

    loadTransactions();
}


function logout() {

    if (confirm("Are you sure you want to logout?")) {

        localStorage.clear();

        window.location.href = "index.html";

    }

}