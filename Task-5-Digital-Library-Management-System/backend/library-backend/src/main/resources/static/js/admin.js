let adminUser = null;

document.addEventListener("DOMContentLoaded", async () => {
    try {
        adminUser = await apiRequest("/auth/me");

        if (adminUser.role !== "ADMIN") {
            alert("Access denied. Admin account required.");
            window.location.href = "login.html";
            return;
        }

        document.getElementById("adminName").textContent = adminUser.fullName;

        await Promise.all([
            loadAdminBooks(),
            loadAdminUsers(),
            loadAdminIssues(),
            loadAdminFines(),
            loadAdminReservations(),
            loadAdminQueries()
        ]);

    } catch (error) {
        alert("Admin session expired. Please log in again.");
        window.location.href = "login.html";
    }
});

function showAdminMessage(message, type = "success") {
    const box = document.getElementById("adminMessage");
    box.textContent = message;
    box.className = `alert alert-${type}`;
}

async function loadAdminBooks() {
    const tbody = document.getElementById("adminBooks");

    try {
        const books = await apiRequest("/books");

        document.getElementById("totalBooks").textContent =
            books.reduce((sum, book) => sum + Number(book.totalQuantity || 0), 0);

        if (!books.length) {
            tbody.innerHTML = '<tr><td colspan="8" class="text-center">No books available.</td></tr>';
            return;
        }

        tbody.innerHTML = books.map(book => `
            <tr>
                <td>${book.id}</td>
                <td>${escapeAdminHTML(book.title)}</td>
                <td>${escapeAdminHTML(book.author)}</td>
                <td>${escapeAdminHTML(book.isbn)}</td>
                <td>${escapeAdminHTML(book.category)}</td>
                <td>${book.totalQuantity}</td>
                <td>${book.availableQuantity}</td>
                <td>
                    <button class="btn btn-sm btn-outline-primary"
                        onclick="editBook(${book.id})">Edit</button>
                    <button class="btn btn-sm btn-outline-danger"
                        onclick="deleteBook(${book.id})">Delete</button>
                </td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML = '<tr><td colspan="8" class="text-danger">Unable to load books.</td></tr>';
        console.error(error);
    }
}

function openBookForm() {
    document.getElementById("bookForm").reset();
    document.getElementById("bookId").value = "";
    document.getElementById("bookFormTitle").textContent = "Add New Book";
    document.getElementById("bookFormContainer").classList.remove("d-none");
}

function closeBookForm() {
    document.getElementById("bookFormContainer").classList.add("d-none");
}

document.getElementById("bookForm").addEventListener("submit", async event => {
    event.preventDefault();

    const id = document.getElementById("bookId").value;

    const book = {
        title: document.getElementById("bookTitle").value.trim(),
        author: document.getElementById("bookAuthor").value.trim(),
        isbn: document.getElementById("bookIsbn").value.trim(),
        category: document.getElementById("bookCategory").value,
        totalQuantity: Number(document.getElementById("bookQuantity").value)
    };

    try {
        await apiRequest(id ? `/admin/books/${id}` : "/admin/books", {
            method: id ? "PUT" : "POST",
            body: JSON.stringify(book)
        });

        showAdminMessage(id ? "Book updated successfully." : "Book added successfully.");
        closeBookForm();
        await loadAdminBooks();

    } catch (error) {
        showAdminMessage(error.message, "danger");
    }
});

async function editBook(id) {
    try {
        const book = await apiRequest(`/books/${id}`);

        document.getElementById("bookId").value = book.id;
        document.getElementById("bookTitle").value = book.title;
        document.getElementById("bookAuthor").value = book.author;
        document.getElementById("bookIsbn").value = book.isbn;
        document.getElementById("bookCategory").value = book.category;
        document.getElementById("bookQuantity").value = book.totalQuantity;

        document.getElementById("bookFormTitle").textContent = "Edit Book";
        document.getElementById("bookFormContainer").classList.remove("d-none");

        window.scrollTo({ top: 0, behavior: "smooth" });

    } catch (error) {
        showAdminMessage(error.message, "danger");
    }
}

async function deleteBook(id) {
    if (!confirm("Are you sure you want to delete this book?")) return;

    try {
        await apiRequest(`/admin/books/${id}`, {
            method: "DELETE"
        });

        showAdminMessage("Book deleted successfully.");
        await loadAdminBooks();

    } catch (error) {
        showAdminMessage(error.message, "danger");
    }
}

async function loadAdminUsers() {
    const tbody = document.getElementById("adminUsers");

    try {
        const users = await apiRequest("/admin/users");

        document.getElementById("totalUsers").textContent =
            users.filter(user => user.role === "USER").length;

        tbody.innerHTML = users.map(user => `
            <tr>
                <td>${user.id}</td>
                <td>${escapeAdminHTML(user.fullName)}</td>
                <td>${escapeAdminHTML(user.email)}</td>
                <td>${escapeAdminHTML(user.role)}</td>
                <td>${user.enabled ? "Active" : "Disabled"}</td>
                <td>
                    ${user.role === "USER" ? `
                        <button class="btn btn-sm btn-outline-warning"
                            onclick="toggleUserStatus(${user.id}, ${!user.enabled})">
                            ${user.enabled ? "Disable" : "Enable"}
                        </button>
                    ` : "-"}
                </td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML = '<tr><td colspan="6" class="text-danger">Unable to load members.</td></tr>';
        console.error(error);
    }
}

async function toggleUserStatus(id, enabled) {
    try {
        await apiRequest(`/admin/users/${id}/status`, {
            method: "PUT",
            body: JSON.stringify({ enabled })
        });

        showAdminMessage("Member status updated.");
        await loadAdminUsers();

    } catch (error) {
        showAdminMessage(error.message, "danger");
    }
}

async function loadAdminIssues() {
    const tbody = document.getElementById("adminIssues");

    try {
        const issues = await apiRequest("/admin/issues");

        document.getElementById("totalIssued").textContent =
            issues.filter(issue => issue.status === "ISSUED").length;

        if (!issues.length) {
            tbody.innerHTML = '<tr><td colspan="5" class="text-center">No issued books.</td></tr>';
            return;
        }

        tbody.innerHTML = issues.map(issue => `
            <tr>
                <td>${escapeAdminHTML(issue.user?.fullName || "Unknown")}</td>
                <td>${escapeAdminHTML(issue.book?.title || "Unknown")}</td>
                <td>${issue.issueDate || "-"}</td>
                <td>${issue.dueDate || "-"}</td>
                <td>${escapeAdminHTML(issue.status)}</td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-danger">Unable to load issues.</td></tr>';
        console.error(error);
    }
}

async function loadAdminFines() {
    const tbody = document.getElementById("adminFines");

    try {
        const fines = await apiRequest("/admin/fines");

        const unpaidTotal = fines
            .filter(fine => !fine.paid)
            .reduce((sum, fine) => sum + Number(fine.amount || 0), 0);

        document.getElementById("totalFines").textContent =
            "₹" + unpaidTotal.toFixed(2);

        if (!fines.length) {
            tbody.innerHTML = '<tr><td colspan="5" class="text-center">No fines found.</td></tr>';
            return;
        }

        tbody.innerHTML = fines.map(fine => `
            <tr>
                <td>${escapeAdminHTML(fine.bookIssue?.user?.fullName || "Unknown")}</td>
                <td>${escapeAdminHTML(fine.bookIssue?.book?.title || "Unknown")}</td>
                <td>₹${Number(fine.amount).toFixed(2)}</td>
                <td>${fine.paid ? "Paid" : "Unpaid"}</td>
                <td>
                    ${!fine.paid ? `
                        <button class="btn btn-sm btn-success"
                            onclick="markFinePaid(${fine.id})">Mark Paid</button>
                    ` : "-"}
                </td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-danger">Unable to load fines.</td></tr>';
        console.error(error);
    }
}

async function markFinePaid(id) {
    if (!confirm("Confirm that this fine has been paid?")) return;

    try {
        await apiRequest(`/admin/fines/${id}/pay`, {
            method: "PUT"
        });

        showAdminMessage("Fine marked as paid.");
        await loadAdminFines();

    } catch (error) {
        showAdminMessage(error.message, "danger");
    }
}

async function loadAdminReservations() {
    const tbody = document.getElementById("adminReservations");

    try {
        const reservations = await apiRequest("/admin/reservations");

        if (!reservations.length) {
            tbody.innerHTML = '<tr><td colspan="5" class="text-center">No reservations found.</td></tr>';
            return;
        }

        tbody.innerHTML = reservations.map(reservation => `
            <tr>
                <td>${escapeAdminHTML(reservation.user?.fullName || "Unknown")}</td>
                <td>${escapeAdminHTML(reservation.book?.title || "Unknown")}</td>
                <td>${reservation.reservationDate || "-"}</td>
                <td>${reservation.expiryDate || "-"}</td>
                <td>${escapeAdminHTML(reservation.status)}</td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-danger">Unable to load reservations.</td></tr>';
        console.error(error);
    }
}

async function loadAdminQueries() {
    const tbody = document.getElementById("adminQueries");

    try {
        const queries = await apiRequest("/admin/queries");

        if (!queries.length) {
            tbody.innerHTML = '<tr><td colspan="5" class="text-center">No queries found.</td></tr>';
            return;
        }

        tbody.innerHTML = queries.map(query => `
            <tr>
                <td>${escapeAdminHTML(query.name)}</td>
                <td>${escapeAdminHTML(query.email)}</td>
                <td>${escapeAdminHTML(query.message)}</td>
                <td>${escapeAdminHTML(query.status)}</td>
                <td>
                    <select class="form-select form-select-sm"
                        onchange="updateQueryStatus(${query.id}, this.value)">
                        <option value="">Change status</option>
                        <option value="PENDING">Pending</option>
                        <option value="IN_PROGRESS">In Progress</option>
                        <option value="RESOLVED">Resolved</option>
                    </select>
                </td>
            </tr>
        `).join("");

    } catch (error) {
        tbody.innerHTML = '<tr><td colspan="5" class="text-danger">Unable to load queries.</td></tr>';
        console.error(error);
    }
}

async function updateQueryStatus(id, status) {
    if (!status) return;

    try {
        await apiRequest(`/admin/queries/${id}/status`, {
            method: "PUT",
            body: JSON.stringify({ status })
        });

        showAdminMessage("Query status updated.");
        await loadAdminQueries();

    } catch (error) {
        showAdminMessage(error.message, "danger");
    }
}

async function logoutAdmin() {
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

function escapeAdminHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#039;"
    })[character]);
}