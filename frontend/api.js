export async function apiGet(url) {
    const response = await fetch(url);

    if (!response.ok) {

        const errorMessage = await response.text()
        throw new Error(errorMessage);
    }
    return response.json();
}
// API functions for Campaign
import { loadAllCampaigns } from "./components/campaign/campaign-forms/campaign-view";

const BASE_URL = "http://localhost:8080";

async function sendCampaignRequest(url, method, campaign = null) {
    const options = {
        method,
        headers: {
            "Content-Type": "application/json"
        }
    };

    if (campaign !== null) {
        options.body = JSON.stringify(campaign);
    }

    const response = await fetch(url, options);

    if (!response.ok) {
        throw new Error(await response.text());
    }

    return response;
}

export async function createCampaign(campaign) {
    await sendCampaignRequest(`${BASE_URL}/campaign`, "POST", campaign);
    await loadAllCampaigns();
}

export async function updateCampaign(campaign, id) {
    await sendCampaignRequest(`${BASE_URL}/campaign/${id}`, "PUT", campaign);
    await loadAllCampaigns();
}

export async function deleteCampaign(id) {
    await sendCampaignRequest(`${BASE_URL}/campaign/delete/${id}`, "DELETE");
    await loadAllCampaigns();
}