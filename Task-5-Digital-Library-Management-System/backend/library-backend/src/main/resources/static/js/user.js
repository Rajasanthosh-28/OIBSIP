let currentUser = null;

document.addEventListener("DOMContentLoaded", async () => {
    try {
        const user = await apiRequest("/auth/me");

        currentUser = user;

        document.getElementById("navUserName").textContent = user.fullName;
        document.getElementById("userName").textContent = user.fullName;

        await Promise.all([
            loadCatalogue(),
            loadIssuedBooks(),
            loadReservations(),
            loadFines()
        ]);

    } catch (error) {
        alert("Your session has expired. Please log in again.");
        window.location.href = "login.html";
    }
});

async function loadCatalogue() {
    const container = document.getElementById("catalogueBooks");
    const keyword = document.getElementById("catalogueSearch").value.trim();

    container.innerHTML = '<div class="col-12 text-center">Loading books...</div>';

    try {
        const endpoint = keyword
            ? `/books/search?keyword=${encodeURIComponent(keyword)}`
            : "/books";

        const books = await apiRequest(endpoint);

        document.getElementById("availableCount").textContent =
            books.reduce((total, book) => total + book.availableQuantity, 0);

        if (!books.length) {
            container.innerHTML =
                '<div class="col-12 text-center text-secondary">No books found.</div>';
            return;
        }

        container.innerHTML = books.map(book => `
            <div class="col-md-4">
                <div class="book-card h-100">
                    <h5>${escapeHTML(book.title)}</h5>
                    <p class="text-secondary">${escapeHTML(book.author)}</p>
                    <p>Category: ${escapeHTML(book.category)}</p>
                    <p>Available: ${book.availableQuantity}</p>
                    ${
            book.availableQuantity > 0
                ? `<button class="btn btn-primary w-100"
                            onclick="issueBook(${book.id})">Issue Book</button>`
                : `<button class="btn btn-outline-primary w-100"
                            onclick="reserveBook(${book.id})">Reserve Book</button>`
        }
                </div>
            </div>
        `).join("");

    } catch (error) {
        container.innerHTML =
            '<div class="col-12 text-danger">Unable to load books.</div>';
        console.error(error);
    }
}

async function issueBook(bookId) {
    if (!confirm("Do you want to issue this book?")) return;

    try {
        await apiRequest("/user/issues", {
            method: "POST",
            body: JSON.stringify({
                userId: currentUser.id,
                bookId: bookId
            })
        });

        alert("Book issued successfully!");

        await loadCatalogue();
        await loadIssuedBooks();

    } catch (error) {
        alert(error.message);
    }
}

async function loadIssuedBooks() {
    const tbody = document.getElementById("issuedBooks");

    try {
        const issues = await apiRequest(`/user/issues/${currentUser.id}`);

        const activeIssues = issues.filter(issue => issue.status === "ISSUED");

        document.getElementById("issuedCount").textContent = activeIssues.length;

        if (!issues.length) {
            tbody.innerHTML =
                '<tr><td colspan="4" class="text-center">No issued books.</td></tr>';
            return;
        }

        tbody.innerHTML = issues.map(issue => `
            <tr>
                <td>${escapeHTML(issue.book?.title || "Unknown")}</td>
                <td>${issue.issueDate || "-"}</td>
                <td>${issue.dueDate || "-"}</td>
                <td>
                    ${escapeHTML(issue.status)}
                    ${
            issue.status === "ISSUED"
                ? `<button class="btn btn-sm btn-primary ms-2"
                            onclick="returnBook(${issue.id})">Return</button>`
                : ""
        }
                </td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML =
            '<tr><td colspan="4" class="text-danger">Unable to load issued books.</td></tr>';
        console.error(error);
    }
}

async function returnBook(issueId) {
    if (!confirm("Are you sure you want to return this book?")) return;

    try {
        await apiRequest(`/user/issues/${issueId}/return`, {
            method: "PUT"
        });

        alert("Book returned successfully!");

        await loadCatalogue();
        await loadIssuedBooks();
        await loadFines();

    } catch (error) {
        alert(error.message);
    }
}

async function reserveBook(bookId) {
    if (!confirm("Do you want to reserve this book?")) return;

    try {
        await apiRequest("/user/reservations", {
            method: "POST",
            body: JSON.stringify({
                userId: currentUser.id,
                bookId: bookId
            })
        });

        alert("Book reserved successfully!");

        await loadReservations();

    } catch (error) {
        alert(error.message);
    }
}

async function loadReservations() {
    const tbody = document.getElementById("reservations");

    try {
        const reservations =
            await apiRequest(`/user/reservations/${currentUser.id}`);

        if (!reservations.length) {
            tbody.innerHTML =
                '<tr><td colspan="4" class="text-center">No reservations.</td></tr>';
            return;
        }

        tbody.innerHTML = reservations.map(reservation => `
            <tr>
                <td>${escapeHTML(reservation.book?.title || "Unknown")}</td>
                <td>${reservation.reservationDate || "-"}</td>
                <td>${reservation.expiryDate || "-"}</td>
                <td>${escapeHTML(reservation.status)}</td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML =
            '<tr><td colspan="4" class="text-danger">Unable to load reservations.</td></tr>';
        console.error(error);
    }
}

async function loadFines() {
    try {
        const fines =
            await apiRequest(`/user/fines/${currentUser.id}/unpaid`);

        const total = fines.reduce(
            (sum, fine) => sum + Number(fine.amount || 0), 0
        );

        document.getElementById("fineAmount").textContent =
            "₹" + total.toFixed(2);

    } catch (error) {
        console.error(error);
    }
}

async function logoutUser() {
    try {
        await apiRequest("/auth/logout", {
            method: "POST"
        });
    } catch (error) {
        console.error(error);
    }

    sessionStorage.removeItem("libraryUser");
    window.location.href = "login.html";
}

function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#039;"
    })[character]);
}