
export function setupNavbarHandlers() {
    console.log("I am in Setup Nav Bar")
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
    // Logout logic will go here when your backend logout endpoint is ready.
}
