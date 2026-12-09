export function navBar(mode = "loggedOut", campaignTitle = "") {
    const isLoggedIn = mode === "loggedIn";

    return `
        <nav class="navbar">
            <a href="#" class="navbar-logo">
                <img src="./components/logo/LoreBound.png" alt="Lorebound logo">
            </a>

            ${campaignTitle
        ? `<h2 class="navbar-campaign-title">${campaignTitle}</h2>`
        : '<a href="#/campaign">Campaigns</a>'
    }    
            <div class="navbar-actions">
                ${isLoggedIn
        ? '<button id="logout-btn">Log out</button>'
        : '<button id="login-btn">Log in</button>'
    }
            </div>
        </nav>
    `;
}