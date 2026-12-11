const BASE_URL = "http://localhost:8080/";

export async function apiGet(url) {
    const response = await fetch(BASE_URL + url);

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage);
    }

    return response.json();
}

export async function apiPost(url, body) {
    const response = await fetch(BASE_URL + url, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(body)
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage);
    }

    return response.json();
}

export async function apiPut(url, body) {
    const response = await fetch(BASE_URL + url, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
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
        method: "DELETE"
    });

    if (!response.ok) {
        const errorMessage = await response.text();
        throw new Error(errorMessage);
    }

    return response;
}

let loggedIn = sessionStorage.getItem("loggedIn") === "true";

export function  setLoggedIn(value) {
    loggedIn = value;
    sessionStorage.setItem("loggedIn", String(value));
}

export function getLoggedIn(){
    return loggedIn;
}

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

function getCsrfToken() {
    const cookie = document.cookie
        .split("; ")
        .find(row => row.startsWith("XSRF-TOKEN="));

    return cookie
        ? decodeURIComponent(cookie.substring("XSRF-TOKEN=".length))
        : null;
}

