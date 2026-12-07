
import { login } from "../../api.js";

export function setupLoginForm() {
    const form = document.getElementById("login-form");

    if (!form) return;

    form.addEventListener("submit", handleLogin);
}

async function handleLogin(event) {
    event.preventDefault();

    const form = event.currentTarget;
    const username = form.elements["username"].value;
    const password = form.elements["password"].value;

    try {
        await login(username, password);

        window.location.hash = "#/campaign";
    } catch (error) {
        console.error(error);
        alert("Invalid username or password");
    }
}
