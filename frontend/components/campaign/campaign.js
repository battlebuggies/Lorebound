
import {
    renderCampaignLandingPage,
    renderCampaignDetails,
    renderCreateCampaignForm
} from "./landing-page/landing-page.js";

const API_BASE_URL = "http://localhost:8080";

let campaigns = [];

async function loadCampaigns() {
    try {
        const response = await fetch(`${API_BASE_URL}/campaign`);

        if (!response.ok) {
            throw new Error("Could not fetch campaigns");
        }

        campaigns = await response.json();
        showCampaigns(campaigns);

    } catch (error) {
        console.error("Campaign loading error:", error);

        document.getElementById("app").innerHTML =
            "<p>Could not load campaigns. Check the console.</p>";
    }
}

export function openCampaign(id) {
    const campaign = campaigns.find(
        c => Number(c.id) === Number(id)
    );

    if (campaign) {
        renderCampaignDetails(campaign, showCampaigns, showEditCampaign);
    }
}

export function showCampaigns() {
    renderCampaignLandingPage(
        campaigns,
        openCampaign,
        showCreateCampaign
    );
}

function showCreateCampaign() {
    renderCreateCampaignForm(showCampaigns, createCampaign);
}

function showEditCampaign(id) {
    const campaign = campaigns.find(c => Number(c.id) === Number(id));

    if (!campaign) return;

    renderCreateCampaignForm(
        showCampaigns,
        createCampaign,
        "edit",
        updateCampaign,
        campaign
    );
}

async function createCampaign(campaign) {
    console.log("createCampaign was called!", campaign);

    const response = await fetch(`${API_BASE_URL}/campaign`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(campaign)
    });

    console.log("Response status:", response.status);

    if (!response.ok) {
        throw new Error(await response.text());
    }

    await loadCampaigns();
}

async function updateCampaign(campaign, id) {
    const response = await fetch(`${API_BASE_URL}/campaign/${id}`, {
        method: "PUT",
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

document.addEventListener("DOMContentLoaded", loadCampaigns);
