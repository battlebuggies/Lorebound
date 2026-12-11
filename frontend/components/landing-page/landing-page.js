import { apiGet } from "../../api.js";

export async function getLandingPage() {
    const campaigns = await apiGet("campaign");

    document.getElementById("content").innerHTML = `
        <div class="landing-page">

            <div class="landing-header">
                <h1>Campaigns</h1>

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