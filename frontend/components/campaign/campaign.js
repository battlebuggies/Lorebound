
const API_BASE_URL = "http://localhost:8080";

let campaigns = [];

async function loadCampaigns() {
    try {
        const response = await fetch(`${API_BASE_URL}/campaign`);

        if (!response.ok) {
            throw new Error("Could not fetch campaigns");
        }

        campaigns = await response.json();
        renderCampaignLandingPage(campaigns);

    } catch (error) {
        console.error("Campaign loading error:", error);
        document.getElementById("app").innerHTML =
            "<p>Could not load campaigns. Check the console.</p>";
    }
}

function openCampaign(id) {
    const campaign = campaigns.find(c => Number(c.id) === Number(id));

    if (campaign) {
        renderCampaignDetails(campaign);
    }
}

function showCampaigns() {
    renderCampaignLandingPage(campaigns);
}

document.addEventListener("DOMContentLoaded", loadCampaigns);
