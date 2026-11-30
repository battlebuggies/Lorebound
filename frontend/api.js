export async function apiGet(url) {
    const response = await fetch(url);

    if (!response.ok) {

        const errorMessage = await response.text()
        throw new Error(errorMessage);
    }
    return response.json();
}