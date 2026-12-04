
import {
    renderCampaignLandingPage,
    renderCampaignDetails,
    renderCreateCampaignForm
} from "../landing-page/landing-page.js";

const API_BASE_URL = "http://localhost:8080";

export let campaigns = [];
export let campaignId = "";
// This fetches all campaigns
async function loadCampaigns() {
    try {
        const response = await fetch(`${API_BASE_URL}/campaign`);

        if (!response.ok) {
            throw new Error("Could not fetch campaigns");
        }

        campaigns = await response.json();
        showCampaigns();

    } catch (error) {
        console.error("Campaign loading error:", error);
        document.getElementById("content").innerHTML =
            "<p>Could not load campaigns. Check the console.</p>";
    }
}

// This finds a campaign by id
function findCampaign(id) {
    return campaigns.find(campaign => Number(campaign.id) === Number(id));
}

// Open campaign details
export function openCampaign(id) {
    const campaign = findCampaign(id);
    campaignId = id;

    if (campaign) {
        renderCampaignDetails(
            campaign,
            showCampaigns,
            showEditCampaign,
            deleteCampaign,
        );
    }
}

// Display campaign list
export function showCampaigns() {
    renderCampaignLandingPage(
        campaigns,
        openCampaign,
        showCreateCampaign

    );
}

// create form
function showCreateCampaign() {
    renderCreateCampaignForm(
        showCampaigns,
        createCampaign,
        "create",
    );
}

// edit form
function showEditCampaign(id) {
    const campaign = findCampaign(id);

    if (!campaign) return;

    renderCreateCampaignForm(
        showCampaigns, // Show Campaign
        createCampaign, // Create Campaign
        "edit", // Mode
        updateCampaign, // Edit campaign
        campaign, // Existing Campaign
        deleteCampaign, // Delete Campaign

    );
}

// API request helper, fetches data as a json
async function getCampaign(url, method, campaign) {
    const response = await fetch(url, {
        method,
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(campaign)
    });

    if (!response.ok) {
        throw new Error(await response.text());
    }

    await loadCampaigns();
}

// Create campaign function
async function createCampaign(campaign) {
    await getCampaign(
        `${API_BASE_URL}/campaign`,
        "POST",
        campaign
    );
    await loadCampaigns();
}

// Update campaign function
async function updateCampaign(campaign, id) {
    await getCampaign(
        `${API_BASE_URL}/campaign/${id}`,
        "PUT",
        campaign
    );

    await loadCampaigns();
}
// Delete campaign function
export async function deleteCampaign(campaignId) {
    console.log(campaignId);
    console.log("we are here in the delete campaign");
    await getCampaign(
        `${API_BASE_URL}/campaign/delete/${campaignId}`,
        "DELETE"
    );

    await loadCampaigns();
}
// Start application
document.addEventListener("DOMContentLoaded", loadCampaigns);
