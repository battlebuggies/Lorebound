export async function apiGet(url) {
const BASE_URL = "http://localhost:8080/";

    const response = await fetch(BASE_URL + url);

    if (!response.ok) {

        const errorMessage = await response.text()
        throw new Error(errorMessage);
    }
    return response.json();
}