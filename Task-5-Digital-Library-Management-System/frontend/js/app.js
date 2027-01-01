document.addEventListener("DOMContentLoaded", function () {
    loadPopularBooks();
});

async function loadPopularBooks() {
    const container = document.getElementById("popularBooks");

    if (!container) return;

    try {
        const books = await apiRequest("/books");

        if (!books.length) {
            container.innerHTML = "<p>No books available currently.</p>";
            return;
        }

        container.innerHTML = books.slice(0, 4).map(book => `
            <div class="book-card">
                <h5>${escapeHTML(book.title)}</h5>
                <p>Author: ${escapeHTML(book.author)}</p>
                <p>Category: ${escapeHTML(book.category)}</p>
                <p>Available: ${book.availableQuantity}</p>
            </div>
        `).join("");

    } catch (error) {
        container.innerHTML = "<p>Unable to load books. Please try again later.</p>";
        console.error(error);
    }
}

async function searchBooks() {
    const keyword = document.getElementById("homeSearch").value.trim();
    const container = document.getElementById("searchResults");

    if (!keyword) {
        container.innerHTML = "<p>Please enter a book title or author.</p>";
        return;
    }

    try {
        const books = await apiRequest(
            `/books/search?keyword=${encodeURIComponent(keyword)}`
        );

        if (!books.length) {
            container.innerHTML = "<p>No matching books found.</p>";
            return;
        }

        container.innerHTML = books.map(book => `
            <div class="book-card">
                <h5>${escapeHTML(book.title)}</h5>
                <p>Author: ${escapeHTML(book.author)}</p>
                <p>Category: ${escapeHTML(book.category)}</p>
                <p>Available: ${book.availableQuantity}</p>
            </div>
        `).join("");

    } catch (error) {
        container.innerHTML = "<p>Unable to search books.</p>";
        console.error(error);
    }
}

function escapeHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);
}