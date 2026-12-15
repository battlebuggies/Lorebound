import { logout, isLoggedIn } from "../login/login-form.js";
import {apiGet} from "../../api.js";
import {handleRoute} from "../../router/router.js";

export async function navBar() {
    const loggedIn = await isLoggedIn();

    const hash = window.location.hash;
    let campaign = null;
    let campaign_Id = null;
    const campaignMatch = hash.match(/^#\/campaign\/(\d+)(?:\/|$)/);
    if (campaignMatch) {
        campaign_Id = Number(campaignMatch[1]);
        campaign = await apiGet("campaign/" + campaign_Id);
    }

    return `
        <nav class="navbar">
            <a href="#" class="navbar-logo">
                <img src="./components/logo/LoreBound.png" alt="Lorebound logo">
            </a>
            
            ${campaign ? `<h2 class="navbar-campaign-title"><a href="#/campaign/${campaign_Id}">${campaign.title}</a></h2>` : '<h2 class="navbar-campaign-title">Campaigns</h2>'}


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
        window.location.hash = "#/";
        await handleRoute();
    } catch (error) {
        console.error("Logout failed:", error);
    }
}

export async function renderNavbar() {
    const navbarDiv = document.getElementById("navbar");

    navbarDiv.innerHTML = await navBar();

    setupNavbarHandlers();
}