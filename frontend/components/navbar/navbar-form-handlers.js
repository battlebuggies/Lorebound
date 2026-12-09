import { setLoggedIn, logout } from "../../api.js";

export function setupNavbarHandlers() {
    const loginBtn = document.getElementById("login-btn");
    const logoutBtn = document.getElementById("logout-btn");

    if (loginBtn) {
        loginBtn.addEventListener("click", () => {
            window.location.hash = "#/login";
        });
    }

    if (logoutBtn) {
        logoutBtn.addEventListener("click", handleLogout);
    }
}

async function handleLogout() {
    try {
        await logout();
        setLoggedIn(false);
        window.location.hash = "#/login";
    } catch (error) {
        console.error("Logout failed:", error);
        alert("Logout failed. Please try again.");
    }
}