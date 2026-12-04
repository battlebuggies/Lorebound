export function navBar(mode = "loggedOut", campaignTitle = "") {
    const isLoggedIn = mode === "loggedIn";

    const app = document.getElementById("navbar");

    app.innerHTML = `
        <nav class="navbar">
           <a href="#" class="navbar-logo">
    <img src="./components/logo/LoreBound.png" alt="Lorebound logo">
           </a>

            ${campaignTitle
        ? `<h2 class="navbar-campaign-title">${campaignTitle}</h2>`
        : ''
    }
            <ul class="navbar-links">
                <li><a href="#home">Home</a></li>
                <li><a href="#campaigns">Campaigns</a></li>
                <li><a href="#about">About</a></li>
            </ul>

            <div class="navbar-actions">
                ${isLoggedIn
        ? '<button id="logout-btn">Log out</button>'
        : '<button id="login-btn">Log in</button>'
    }
            </div>
        </nav>
    `;
}