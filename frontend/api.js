const BASE_URL = "http://localhost:8080/";

export async function apiGet(url) {
    const response = await fetch(BASE_URL + url, {
        credentials: "include"
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage);
    }

    return response.json();
}
// implemented function, so you need to be logged in to access this
export async function apiPost(url, body) {
    const response = await fetch(BASE_URL + url, {
        method: "POST",
        credentials: "include",
        headers: {
            "Content-Type": "application/json",
            "X-XSRF-TOKEN": getCsrfToken()
        },
        body: JSON.stringify(body)
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage);
    }

    //Login returns a text while campaign return a json, so a check is added here
    const contentType = response.headers.get("content-type") || "";

    if (contentType.includes("application/json")) {
        return response.json();
    }

    return response.text();
}

export async function apiPut(url, body) {
    const response = await fetch(BASE_URL + url, {
        method: "PUT",
        credentials: "include",
        headers: {
            "Content-Type": "application/json",
            "X-XSRF-TOKEN" : getCsrfToken()
        },
        body: JSON.stringify(body)
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage);
    }

    return response;
}

export async function apiDelete(url) {
    const response = await fetch(BASE_URL + url, {
        method: "DELETE",
        credentials: "include",
        headers: {
            "X-XSRF-TOKEN" : getCsrfToken()
        }
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage);
    }

    return response;
}
// Gets cookie/token
export function getCsrfToken() {
    const cookie = document.cookie
        .split("; ")
        .find(row => row.startsWith("XSRF-TOKEN="));

    return cookie
        ? decodeURIComponent(cookie.substring("XSRF-TOKEN=".length))
        : null;
}

export async function getSessionLogs(campaignId) {
    return await apiGet(`logs/${campaignId}`);
}

export async function deleteSessionLog(logId) {
    return await apiDelete(`delete-log/${logId}`);
}