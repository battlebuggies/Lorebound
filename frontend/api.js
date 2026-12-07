
const BASE_URL = "http://localhost:8080";

export async function loadAllCampaigns() {
    const response = await fetch(`${BASE_URL}/campaign`, {
        credentials: "include"
    });

    if (!response.ok) {
        throw new Error("Could not fetch campaigns");
    }

    return await response.json();
}

export async function getCampaign(id) {
    const response = await fetch(`${BASE_URL}/campaign/${id}`, {
        credentials: "include"
    });

    if (!response.ok) {
        throw new Error("Could not fetch campaign");
    }

    return await response.json();
}

async function sendCampaignRequest(url, method, campaign = null) {
    const options = {
        method,
        credentials: "include",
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
    return sendCampaignRequest(`${BASE_URL}/campaign`, "POST", campaign);
}

export async function updateCampaign(campaign, id) {
    return sendCampaignRequest(`${BASE_URL}/campaign/${id}`, "PUT", campaign);
}

export async function deleteCampaign(id) {
    return sendCampaignRequest(`${BASE_URL}/campaign/delete/${id}`, "DELETE");
}

export async function login(username, password) {
    const response = await fetch(`${BASE_URL}/login`, {
        method: "POST",
        credentials: "include",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ username, password })
    });

    if (!response.ok) {
        throw new Error("Login failed");
    }

    return response;
}
