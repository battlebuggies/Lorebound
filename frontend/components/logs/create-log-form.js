export function setupSessionLogForm(mode = "create", existingLog = null, onSuccess = null) {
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
                const updatedLog = await updateSessionLog(
                    existingLog.id, title, body
                );

                console.log("Updated session log:", updatedLog);
            } else {
                const id = await createSessionLog(
                    campaignId, title, body
                );

                console.log("Created session log:", id);
                form.reset();
                window.location.hash = `#/campaign?campaign_id=${campaignId}`;
            }

            if (onSuccess && form.isConnected) {
                await onSuccess();
            }

        } catch (error) {
            console.error(error);
        }
    });
}

// This is basically made to avoid duplicate code, so a mode decides if its editing or creating.
export function getCreateSessionLogForm(campaignId, mode = "create") {
    campaignId = Number(campaignId);

    if (!Number.isInteger(campaignId) || campaignId <= 0) {
        return "<h1>Campaign ID is invalid</h1>";
    }

    const isEdit = mode === "edit";

    return `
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
            <textarea id="body" name="body"
                      maxlength="900" required></textarea>

            <br><br>

            <button type="submit">
                ${isEdit ? "Save Changes" : "Create Session Log"}
            </button>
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

async function updateSessionLog(logId, title, body) {
    const response = await fetch(
        `http://localhost:8080/edit-log/${logId}`,
        {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ title, body })
        }
    );

    if (!response.ok) {
        const error = await response.text();
        throw new Error(`HTTP ${response.status}: ${error}`);
    }

    return await response.json();
}