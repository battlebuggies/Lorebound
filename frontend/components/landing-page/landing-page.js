import {apiGet} from "../../api.js";
import {isLoggedIn} from "../login/login-form.js";

// Lists all campaigns
export async function getLandingPage() {
    const campaigns = await apiGet("campaign");
    const loggedIn = await isLoggedIn();

    document.getElementById("content").innerHTML = `
        <h1>Campaigns</h1>

        ${loggedIn ? `
        <a href="#/campaign/create">Create Campaign</a>
    ` : ""}
        <div class="campaign-grid">
            ${campaigns.map(campaign => `
                <div class="campaign-card">
                    <a href="#/campaign/${campaign.id}">
                        <div class="campaign-banner-img"
                             style="background-image: url('${campaign.bannerPath || ""}')">
                            <h2>${campaign.title}</h2>
                        </div>
                    </a>
                </div>
            `).join("")}
        </div>
    `;
}