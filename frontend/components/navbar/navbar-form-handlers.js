import {setLoggedIn, logout} from "../../api.js";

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
    setLoggedIn(false);
    await logout();
    window.location.hash = "#/login";
}
