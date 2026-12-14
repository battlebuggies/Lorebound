
import { apiPost, apiPut } from "../../api.js";

export function setupSessionLogForm(
    mode = "create",
    existingLog = null,
    onSuccess = null
) {
    const form = document.getElementById("createSessionLogForm");

    if (!form) return;

    if (mode === "edit") {
        if (!existingLog) {
            throw new Error("Missing session log");
        }

        form.elements.title.value = existingLog.title;
        form.elements.body.value = existingLog.body;
    }

    form.addEventListener("submit", async (event) => {
        event.preventDefault();

        const formData = new FormData(form);

        const campaignId = formData.get("campaign_id");
        const title = formData.get("title");
        const body = formData.get("body");

        try {
            if (mode === "edit") {
                await updateSessionLog(
                    existingLog.id,
                    title,
                    body
                );

                console.log("Updated session log:", existingLog.id);
            } else {
                const id = await createSessionLog(
                    campaignId,
                    title,
                    body
                );

                console.log("Created session log:", id);

                if (form.isConnected) {
                    form.reset();
                    window.location.hash = `#/campaign/${campaignId}`;
                }
            }

            if (onSuccess && form.isConnected) {
                await onSuccess();
            }

        } catch (error) {
            console.error(error);
            alert("Could not save session log: " + error.message);
        }
    });
}

// Used by the router
export function getCreateSessionLogForm(params) {
    const campaignId = params.get("campaign_id");

    document.getElementById("content").innerHTML =
        getSessionLogFormHTML(campaignId);
}

// Reusable HTML for both create and edit
export function getSessionLogFormHTML(
    campaignId,
    mode = "create"
) {
    campaignId = Number(campaignId);

    if (!Number.isInteger(campaignId) || campaignId <= 0) {
        return "<h1>Campaign ID is invalid</h1>";
    }

    const isEdit = mode === "edit";

    return `
        ${isEdit ? '' : `<a href="#/campaign/${campaignId}">← Back to campaigns</a>`}
        <h1>${isEdit ? "Edit Session Log" : "Create Session Log"}</h1>

        <form id="createSessionLogForm">
            <input type="hidden" name="campaign_id"
                   value="${campaignId}">

            <label for="title">Title:</label>
            <br>
            <input type="text" id="title" name="title"
                   maxlength="50" required>

            <br><br>

            <label for="body">Body:</label>
            <br>
            <textarea id="body" name="body" required></textarea>

            <br><br>

            <button type="submit">
                ${isEdit ? "Save Changes" : "Create Session Log"}
            </button>
        </form>
    `;
}

async function createSessionLog(campaignId, title, body) {
    return await apiPost(`create-log/${campaignId}`, {
        title,
        body
    });
}

async function updateSessionLog(logId, title, body) {
    return await apiPut(`edit-log/${logId}`, {
        title,
        body
    });
}
