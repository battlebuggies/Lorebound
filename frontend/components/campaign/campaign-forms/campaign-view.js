import {
    loadAllCampaigns,
    getCampaign as fetchCampaign
} from "../../../api.js";

import { getEditCampaignForm } from "./form.js";

// Gets existing campaign data for the edit form
export async function getEditCampaign(params) {
    const id = params.get("campaignId");
    const campaign = await fetchCampaign(id);

    return getEditCampaignForm(campaign);
}

// Lists all campaigns
export async function getAllCampaigns() {
    const campaigns = await loadAllCampaigns();

    return `
        <h1>Campaigns</h1>

        <a href="#/createCampaign">+ Create Campaign</a>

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

// Displays the selected campaign, and fetches existing campaign data into the input form
export async function getCampaign(id) {
    const campaign = await fetchCampaign(id);

    return `
        <a href="#/campaign">← Back to campaigns</a>

        <h1>${campaign.title}</h1>

        <img src="${campaign.bannerPath || ""}"
             alt="${campaign.title}"
             class="campaign-detail-banner">

        <p>${campaign.description || "No description available."}</p>

        <a href="#/editCampaign/${campaign.id}">Edit Campaign</a>
    `;
}