import {apiPost} from "../../api.js";

export function getLoginForm() {
    return `
        <h1>Log in</h1>

        <form id="login-form">
            <label for="username">Username</label>
            <input
                type="text"
                id="username"
                required
            >

            <label for="password">Password</label>
            <input
                type="password"
                id="password"
                required
            >

            <button type="submit">Log in</button>
        </form>

        <p id="login-error"></p>
    `;
}

export async function renderLoginForm() {
    document.getElementById("content").innerHTML = getLoginForm();
    const form = document.getElementById("login-form");


    if (!form) {
        console.error("Login form not found");
        return;
    }

    form.addEventListener("submit", handleLogin);
}

async function handleLogin(event) {
    event.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    try {
        await apiPost(`auth/login`, {username, password});

        window.location.hash = `#/`;
    } catch (error) {
        console.error("Login error:", error);

        document.getElementById("login-error").textContent =
            "Login failed. Check your username and password.";
    }
}