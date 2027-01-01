document.addEventListener("DOMContentLoaded", function () {
    const loginForm = document.getElementById("loginForm");
    const registerForm = document.getElementById("registerForm");

    if (loginForm) {
        loginForm.addEventListener("submit", handleLogin);
    }

    if (registerForm) {
        registerForm.addEventListener("submit", handleRegistration);
    }
});

function togglePassword(button) {
    const password = document.getElementById("password");

    if (password.type === "password") {
        password.type = "text";
        button.textContent = "Hide";
    } else {
        password.type = "password";
        button.textContent = "Show";
    }
}

async function handleLogin(event) {
    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const message = document.getElementById("loginMessage");
    const button = document.getElementById("loginButton");

    button.disabled = true;
    button.textContent = "Signing in...";

    try {
        const user = await apiRequest("/auth/login", {
            method: "POST",
            body: JSON.stringify({ email, password })
        });

        sessionStorage.setItem("libraryUser", JSON.stringify({
            id: user.id,
            fullName: user.fullName,
            email: user.email,
            role: user.role
        }));

        message.innerHTML = `
            <div class="alert alert-success">
                Login successful! Welcome, ${escapeAuthHTML(user.fullName)}.
            </div>
        `;

        setTimeout(() => {
            window.location.href = user.role === "ADMIN"
                ? "admin-dashboard.html"
                : "user-dashboard.html";
        }, 800);

    } catch (error) {
        message.innerHTML = `
            <div class="alert alert-danger">
                ${escapeAuthHTML(error.message)}
            </div>
        `;
    } finally {
        button.disabled = false;
        button.textContent = "Sign In →";
    }
}

async function handleRegistration(event) {
    event.preventDefault();

    const fullName = document.getElementById("fullName").value.trim();
    const email = document.getElementById("registerEmail").value.trim();
    const password = document.getElementById("registerPassword").value;
    const confirmPassword = document.getElementById("confirmPassword").value;

    const message = document.getElementById("registerMessage");
    const button = document.getElementById("registerButton");

    if (password.length < 8) {
        message.innerHTML = `
            <div class="alert alert-warning">
                Password must contain at least 8 characters.
            </div>
        `;
        return;
    }

    if (password !== confirmPassword) {
        message.innerHTML = `
            <div class="alert alert-warning">
                Passwords do not match.
            </div>
        `;
        return;
    }

    button.disabled = true;
    button.textContent = "Creating account...";

    try {
        const result = await apiRequest("/auth/register", {
            method: "POST",
            body: JSON.stringify({
                fullName,
                email,
                password
            })
        });

        message.innerHTML = `
            <div class="alert alert-success">
                Account created successfully! Redirecting to login...
            </div>
        `;

        document.getElementById("registerForm").reset();

        setTimeout(() => {
            window.location.href = "login.html";
        }, 1500);

    } catch (error) {
        message.innerHTML = `
            <div class="alert alert-danger">
                ${escapeAuthHTML(error.message)}
            </div>
        `;
    } finally {
        button.disabled = false;
        button.textContent = "Create My Account →";
    }
}

function escapeAuthHTML(value) {
    return String(value ?? "").replace(/[&<>"']/g, character => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[character]);
}