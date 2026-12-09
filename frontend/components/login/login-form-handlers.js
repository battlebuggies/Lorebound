import {login, setLoggedIn} from "../../api.js";

export function setupLoginForm() {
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
        await login(username, password);

        setLoggedIn(true);
        window.location.hash = "#/campaign";
    } catch (error) {
        console.error("Login error:", error);

        document.getElementById("login-error").textContent =
            "Login failed. Check your username and password.";
    }
}