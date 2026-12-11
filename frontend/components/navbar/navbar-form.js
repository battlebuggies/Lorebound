import { logout, isLoggedIn } from "../login/login-form.js";

export async function navBar(campaignTitle = "") {
    const loggedIn = await isLoggedIn();

    return `
        <nav class="navbar">
            <a href="#" class="navbar-logo">
                <img src="./components/logo/LoreBound.png" alt="Lorebound logo">
            </a>

            ${campaignTitle
        ? `<h2 class="navbar-campaign-title">${campaignTitle}</h2>`
        : '<a href="#/">Campaigns</a>'
    }

            <div class="navbar-actions">
                ${loggedIn
        ? '<button id="logout-btn">Log out</button>'
        : '<button id="login-btn">Log in</button>'
    }
            </div>
        </nav>
    `;
}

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
        await renderNavbar();
        window.location.hash = "#/";
    } catch (error) {
        console.error("Logout failed:", error);
    }
}

export async function renderNavbar(campaignTitle = "") {
    const navbarDiv = document.getElementById("navbar");

    navbarDiv.innerHTML = await navBar(campaignTitle);

    setupNavbarHandlers();
}