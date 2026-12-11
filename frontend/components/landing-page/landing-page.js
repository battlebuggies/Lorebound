import {apiGet} from "../../api.js";
// Lists all campaigns
export async function getLandingPage() {
    const campaigns = await apiGet("campaign");

    document.getElementById("content").innerHTML = `
    <div class="campaign-page">

        <div class="page-header">
            <a class="create-btn" href="#/campaign/create">
                + Create Campaign
            </a>
        </div>

        <div class="campaign-grid">
            ${campaigns.map(campaign => `
                <div class="campaign-card">
                    <a href="#/campaign/${campaign.id}">
                        <div
                            class="campaign-banner-img"
                            style="background-image: url('${campaign.bannerPath || ""}')"
                        >
                            <h2>${campaign.title}</h2>
                        </div>
                    </a>
                </div>
            `).join("")}
        </div>

    </div>
`;
}