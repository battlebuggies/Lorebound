import {
    loadAllCampaigns,
    getCampaign as fetchCampaign
} from "../../../api.js";

import {getEditCampaignForm} from "./form.js";
import {isLoggedIn} from "../../../api.js";

// fetches existing campaign data for the edit form
export async function getEditCampaign(id) {
    const campaign = await fetchCampaign(id);
    const loggedIn = await isLoggedIn();

    return getEditCampaignForm(campaign);
}

// Lists all campaigns
export async function getAllCampaigns() {
    const campaigns = await loadAllCampaigns();
    const loggedIn = await isLoggedIn();

    return `
        <h1>Campaigns</h1>

        ${loggedIn ? '<a href="#/createCampaign">+ Create Campaign</a>' : ""}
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

// Displays the selected campaign, and injects existing campaign data into the input form
export async function getCampaign(id) {
    const campaign = await fetchCampaign(id);
    const loggedIn = await isLoggedIn();

    return `
        <a href="#/campaign">← Back to campaigns</a>

        <h1>${campaign.title}</h1>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>

        ${loggedIn ? `<a href="#/editCampaign/${campaign.id}">Edit Campaign</a>` : ""}
    `;
}