import { apiPost } from "../../api.js";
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


export function getCreateSessionLogForm(params) {
    const campaignId = params.get("campaign_id");
    const content = document.getElementById("content");

    if (!campaignId || !/^\d+$/.test(campaignId)) {
        content.innerHTML = "<h1>Campaign ID is invalid</h1>";
        return;
    }

    content.innerHTML = `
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
    return await apiPost(`create-log/${campaignId}`, {
        title,
        body
    });
}