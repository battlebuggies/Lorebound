
const BASE_URL = "http://localhost:8080";

// ==============================
// CSRF token
// ==============================

function getCsrfToken() {
    const cookie = document.cookie
        .split("; ")
        .find(row => row.startsWith("XSRF-TOKEN="));

    return cookie
        ? decodeURIComponent(cookie.substring("XSRF-TOKEN=".length))
        : null;
}

// ==============================
// Generic API functions
// ==============================

async function apiRequest(url, method = "GET", body = null) {
    const headers = {};

    if (body !== null) {
        headers["Content-Type"] = "application/json";
    }

    if (method !== "GET") {
        const csrfToken = getCsrfToken();

        if (csrfToken) {
            headers["X-XSRF-TOKEN"] = csrfToken;
        }
    }

    const options = {
        method,
        credentials: "include",
        headers
    };

    if (body !== null) {
        options.body = JSON.stringify(body);
    }

    const normalizedUrl = url.startsWith("/")
        ? url
        : "/" + url;

    const response = await fetch(
        BASE_URL + normalizedUrl,
        options
    );

    if (!response.ok) {
        throw new Error(await response.text());
    }

    return response;
}

export async function apiGet(url) {
    const response = await apiRequest(url);
    return response.json();
}

export async function apiPost(url, body) {
    const response = await apiRequest(url, "POST", body);
    return response.json();
}

export async function apiPut(url, body) {
    return apiRequest(url, "PUT", body);
}

export async function apiDelete(url) {
    return apiRequest(url, "DELETE");
}

// ==============================
// Authentication
// ==============================

export async function login(username, password) {
    const response = await apiRequest(
        "/auth/login",
        "POST",
        { username, password }
    );

    return response.text();
}

export async function logout() {
    const response = await apiRequest(
        "/auth/logout",
        "POST"
    );

    return response.text();
}

export async function getUser() {
    return apiGet("/user");
}

export async function isLoggedIn() {
    try {
        await getUser();
        return true;
    } catch (error) {
        return false;
    }
}

// ==============================
// Campaign API
// ==============================

export async function loadAllCampaigns() {
    return apiGet("/campaign");
}

export async function getCampaign(id) {
    return apiGet(`/campaign/${id}`);
}

export async function createCampaign(campaign) {
    return apiRequest("/campaign", "POST", campaign);
}

export async function updateCampaign(campaign, id) {
    return apiPut(`/campaign/${id}`, campaign);
}

export async function deleteCampaign(id) {
    return apiDelete(`/campaign/delete/${id}`);
}

// ==============================
// Frontend authentication state
// ==============================

let loggedIn = sessionStorage.getItem("loggedIn") === "true";

export function setLoggedIn(value) {
    loggedIn = value;
    sessionStorage.setItem("loggedIn", String(value));
}

export function getLoggedIn() {
    return loggedIn;
}
