export async function apiGet(url) {
    const response = await fetch(url);

    if (!response.ok) {

        const errorMessage = await response.text()
        throw new Error(errorMessage);
    }
    return response.json();
}

export async function getSessionLogs(campaignId) {
    const response = await fetch(
        `http://localhost:8080/logs/${campaignId}`
    );

    if (!response.ok){
        throw new Error("Failed to fetch session los");
    }

    return await response.json();
}

export async function deleteSessionLog(logId) {
    const response = await fetch(
        `http://localhost:8080/delete-log/${logId}`,
        {
            method: "DELETE"
        }
    );

    if (!response.ok) {
        const error = await response.text();
        throw new Error(`HTTP ${response.status}: ${error}`);
    }
}