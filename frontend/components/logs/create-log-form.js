export function setupSessionLogForm() {
    const form = document.getElementById("createSessionLogForm");

    if (!form) return;

    form.addEventListener("submit", async (event) => {
        event.preventDefault();

        const formData = new FormData(form);

        const campaignId = formData.get("campaign_id");
        const title = formData.get("title");
        const body = formData.get("body");

        try {
            const id = await createSessionLog(campaignId, title, body);

            console.log("Created session log:", id);
            form.reset();
        } catch (error) {
            console.error(error);
        }
    });
}

export function getCreateSessionLogForm(campaignId) {
    // TODO: Should be changed that it takes it in dynamically from a button in the campaign page
    campaignId = 2; // Just for testing

    if (!campaignId) return '<h1>Campaign ID is invalid</h1>';

    return `
        <h1>Create Session Log</h1>

        <form id="createSessionLogForm">
            <input type="hidden" name="campaign_id"
                   value="${campaignId}">

            <label for="title">Title:</label>
            <br>
            <input type="text" id="title" name="title" required>

            <br><br>

            <label for="body">Body:</label>
            <br>
            <textarea id="body" name="body" required></textarea>

            <br><br>

            <button type="submit">Create Session Log</button>
        </form>
    `;
}

async function createSessionLog(campaignId, title, body) {
    const response = await fetch(
        `http://localhost:8080/create-log/${campaignId}`,
        {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ title, body })
        }
    );

    if (!response.ok) {
        const error = await response.text();
        console.error("Backend response:", error);
        throw new Error(`HTTP ${response.status}: ${error}`);
    }

    return await response.json();
}