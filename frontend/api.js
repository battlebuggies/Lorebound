const BASE_URL = "http://localhost:8080";

//Connection to backend login
export async function login(username, password) {
    const response = await fetch(`${BASE_URL}/auth/login`, {
        method: "POST",
        credentials: "include",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ username, password })
    });

    if (!response.ok) {
        throw new Error(await response.text());
    }

    return await response.text();
}

export async function logout() {
    const response = await fetch(`${BASE_URL}/auth/logout`, {
        method: "POST",
        credentials: "include",
        headers: {
            "X-XSRF-TOKEN": getCsrfToken()
        }
    });

    if (!response.ok) {
        throw new Error(await response.text());
    }

    return await response.text();
}

export async function getUser() {
    const response = await fetch(`${BASE_URL}/user`, {
        credentials: "include"
    });

    if (!response.ok) {
        throw new Error("Could not fetch user");
    }

    return await response.json();
}
//Logged in check
export async function isLoggedIn() {
    try {
        await getUser();
        return true;
    } catch (error) {
        return false;
    }
}

//Gets cookie and reads it, for the POST PUT DELETE functions
function getCsrfToken() {
    const cookie = document.cookie
        .split("; ")
        .find(row => row.startsWith("XSRF-TOKEN="));

    return cookie
        ? decodeURIComponent(cookie.substring("XSRF-TOKEN=".length))
        : null;
}
//Connection with Backend for Campaign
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
        credentials: "include",
        headers: {
            "Content-Type": "application/json",
            "X-XSRF-TOKEN": getCsrfToken()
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

// Uses the helper and given methods
export async function createCampaign(campaign) {
    return sendCampaignRequest(`${BASE_URL}/campaign`, "POST", campaign);
}

export async function updateCampaign(campaign, id) {
    return sendCampaignRequest(`${BASE_URL}/campaign/${id}`, "PUT", campaign);
}

export async function deleteCampaign(id) {
    return sendCampaignRequest(`${BASE_URL}/campaign/delete/${id}`, "DELETE");
}

// Maybe should be an auth file:

let loggedIn = sessionStorage.getItem("loggedIn") === "true";

export function  setLoggedIn(value) {
    loggedIn = value;
    sessionStorage.setItem("loggedIn", String(value));
}

export function getLoggedIn(){
    return loggedIn;
}

