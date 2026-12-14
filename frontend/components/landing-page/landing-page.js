import {apiGet} from "../../api.js";
import {isLoggedIn} from "../login/login-form.js";

// Lists all campaigns
export async function getLandingPage() {
    const campaigns = await apiGet("campaign");
    const loggedIn = await isLoggedIn();

    document.getElementById("content").innerHTML = `
        <div class="landing-page">

            <div class="landing-header">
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
                <a href="#/campaign/create" class="landing-create-btn">
                    + Create Campaign
                </a>
            </div>

            <div class="landing-campaign-grid">
                ${campaigns.map(campaign => `
                    <div class="landing-campaign-card">

                        <a href="#/campaign/${campaign.id}">
                            <div
                                class="landing-campaign-banner"
                                style="background-image: url('${campaign.bannerPath || ""}')"
                            >
                                <div class="landing-campaign-overlay">
                                    <h2>${campaign.title}</h2>
                                </div>
                            </div>
                        </a>

                    </div>
                `).join("")}
            </div>

        </div>
    `;
}