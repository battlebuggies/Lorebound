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