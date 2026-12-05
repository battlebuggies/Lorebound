const BASE_URL = "http://localhost:8080";



//Connection with Backend
export async function loadAllCampaigns() {
    try {
        const response = await fetch(`${BASE_URL}/campaign`);

        if (!response.ok) {
            throw new Error("Could not fetch campaigns");
        }
        return await response.json();

    } catch (error) {
        console.error("Campaign loading error:", error);
        throw error;
    }

}
export async function getCampaign(id) {

//Connection with Backend, uses controller endpoint: getCampaignById
    const response = await fetch(`${BASE_URL}/campaign/${id}`);

    if (!response.ok) {
        throw new Error("Could not fetch campaign");
    }

    return await response.json();
}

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

// TODO: POST, PUT, DELETE need to implemented so that the btns does its function

export async function createCampaign(campaign) {
    return sendCampaignRequest(`${BASE_URL}/campaign`, "POST", campaign);
}

export async function updateCampaign(campaign, id) {
    return sendCampaignRequest(`${BASE_URL}/campaign/${id}`, "PUT", campaign);
}

export async function deleteCampaign(id) {
    return sendCampaignRequest(`${BASE_URL}/campaign/delete/${id}`, "DELETE");
}